# ChatGPT Tutorial Android App

A simple Android chat application that integrates with Google's Gemini AI API to provide conversational AI functionality.

## Features

- Clean, minimal chat interface
- Real-time messaging with Gemini AI
- Auto-scrolling conversation view
- Network error handling
- Secure API key management

## How it Works

The app provides a simple chat interface where users can:
1. Type messages in the input field
2. Send messages to Google's Gemini AI model
3. Receive AI-generated responses in real-time
4. View the full conversation history

## Technical Implementation

- **Architecture**: Single Activity with Retrofit for networking
- **API**: Google Gemini 1.5 Flash model via REST API
- **UI**: Material Design components with constraint layout
- **Networking**: Retrofit + OkHttp + Gson for JSON parsing
- **API Key**: Securely injected via BuildConfig from local.properties

## Setup

1. Clone the repository
2. Open in Android Studio
3. Get a Gemini API key from [Google AI Studio](https://makersuite.google.com/app/apikey)
4. Add your API key to `local.properties`:
   ```
   GEMINI_API_KEY=your_actual_api_key_here
   ```
5. Build and run the app

## Project Structure

```
app/src/main/java/com/example/chatgpttutorial/
├── MainActivity.java          # Main chat interface
├── model/
│   ├── GenerateContentRequest.java   # Request models
│   └── GenerateContentResponse.java  # Response models
└── net/
    ├── ApiClient.java        # Retrofit configuration
    └── GeminiService.java    # API interface
```

## Dependencies

- AndroidX (AppCompat, Material, ConstraintLayout)
- Retrofit 2.11.0 (HTTP client)
- Gson converter 2.11.0 (JSON parsing)
- OkHttp 4.12.0 (HTTP implementation)

## Requirements

- Android 7.0 (API 24) or higher
- Internet permission for API calls
- Valid Gemini API key

## Security Notes

- API keys are stored in `local.properties` (git-ignored)
- Keys are injected at build time via BuildConfig
- Never commit API keys to version control
- For production apps, consider proxying API calls through your backend

## License

This project is for educational purposes.