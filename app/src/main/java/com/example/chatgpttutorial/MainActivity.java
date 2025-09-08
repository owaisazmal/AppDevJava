// app/src/main/java/com/example/chatgpttutorial/MainActivity.java
package com.example.chatgpttutorial;

import android.os.Bundle;                  // lifecycle bundle
import android.text.TextUtils;             // empty string checks
import android.widget.Button;              // UI widgets
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;                   // to quickly build lists

import com.example.chatgpttutorial.model.GenerateContentRequest;
import com.example.chatgpttutorial.model.GenerateContentResponse;
import com.example.chatgpttutorial.net.ApiClient;
import com.example.chatgpttutorial.net.GeminiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Minimal chat screen:
 * - User types in EditText and taps Send.
 * - We call Gemini generateContent and append the reply to the transcript TextView.
 */
public class MainActivity extends AppCompatActivity {

    // UI references
    private TextView textTranscript; // conversation log
    private EditText editPrompt;     // input field
    private Button btnSend;          // send button
    private ScrollView scrollView;   // to auto-scroll to bottom

    // Retrofit service
    private GeminiService gemini;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // inflate XML layout

        // Grab UI by IDs
        textTranscript = findViewById(R.id.textTranscript);
        editPrompt     = findViewById(R.id.editPrompt);
        btnSend        = findViewById(R.id.btnSend);
        scrollView     = findViewById(R.id.scrollView);

        // Build Retrofit service
        gemini = ApiClient.gemini();

        // Handle send button tap
        btnSend.setOnClickListener(v -> {
            String prompt = editPrompt.getText().toString().trim();

            if (TextUtils.isEmpty(prompt)) {
                Toast.makeText(this, "Type something first", Toast.LENGTH_SHORT).show();
                return;
            }

            // Show the user's message in the transcript
            appendLine("You: " + prompt);

            // Clear input and disable the button while sending
            editPrompt.setText("");
            setSending(true);

            // Build Gemini request:
            // contents = [ { role: "user", parts: [ { text: prompt } ] } ]
            GenerateContentRequest.Part part = new GenerateContentRequest.Part(prompt);
            GenerateContentRequest.Content content =
                    new GenerateContentRequest.Content("user", Arrays.asList(part));
            GenerateContentRequest body =
                    new GenerateContentRequest(Arrays.asList(content));

            // Get API key from BuildConfig (injected from local.properties by Gradle)
            String apiKey = BuildConfig.GEMINI_API_KEY;
            if (TextUtils.isEmpty(apiKey)) {
                setSending(false);
                appendLine("Bot: [Missing API key. Put GEMINI_API_KEY in local.properties]");
                return;
            }

            // Fire the async HTTP call
            gemini.generateContent(apiKey, body).enqueue(new Callback<GenerateContentResponse>() {
                @Override
                public void onResponse(@NonNull Call<GenerateContentResponse> call,
                                       @NonNull Response<GenerateContentResponse> response) {
                    setSending(false);

                    if (!response.isSuccessful() || response.body() == null) {
                        appendLine("Bot: [Error " + response.code() + "]");
                        return;
                    }

                    // Parse first candidate’s first part text
                    GenerateContentResponse resp = response.body();
                    String reply = "[no text]";
                    if (resp.candidates != null && !resp.candidates.isEmpty()
                            && resp.candidates.get(0).content != null
                            && resp.candidates.get(0).content.parts != null
                            && !resp.candidates.get(0).content.parts.isEmpty()
                            && resp.candidates.get(0).content.parts.get(0).text != null) {
                        reply = resp.candidates.get(0).content.parts.get(0).text;
                    }

                    appendLine("Bot: " + reply.trim());
                }

                @Override
                public void onFailure(@NonNull Call<GenerateContentResponse> call,
                                      @NonNull Throwable t) {
                    setSending(false);
                    appendLine("Bot: [Network error] " + t.getMessage());
                }
            });
        });
    }

    /** Append a line to the transcript and scroll to bottom. */
    private void appendLine(String line) {
        String current = textTranscript.getText().toString();
        String next = current.isEmpty() ? line : current + "\n\n" + line;
        textTranscript.setText(next);
        scrollView.post(() -> scrollView.fullScroll(ScrollView.FOCUS_DOWN));
    }

    /** Disable/enable the Send button while requests are in flight. */
    private void setSending(boolean sending) {
        btnSend.setEnabled(!sending);
        btnSend.setText(sending ? "Sending…" : "Send");
    }
}
