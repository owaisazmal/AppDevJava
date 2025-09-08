import java.util.Properties
// --- Plugins block: applies the Android application Gradle plugin via version catalogs alias ---

plugins {
    alias(libs.plugins.android.application)
}
// --- Read API key from local.properties and expose it to BuildConfig ---
// We read *at configuration time* so the generated BuildConfig.java will contain a string constant.

// Load local.properties from the project root (never commit secrets to source control)
val localProps = Properties().apply {
    val f = rootProject.file("local.properties")
    if (f.exists()) {
        f.inputStream().use { load(it) }
    }
}

// Fetch the key (empty if not present, so you get a friendly runtime error instead of a crash)
val GEMINI_API_KEY: String = localProps.getProperty("GEMINI_API_KEY", "")

android {
    // Package namespace used to generate R/BuildConfig classes
    namespace = "com.example.chatgpttutorial"

    // Compile against Android 15 (API 36). If you don’t have 36 installed, drop to 35.
    compileSdk = 36

    defaultConfig {
        // Application ID as seen on the device / Play Console
        applicationId = "com.example.chatgpttutorial"

        // Minimum supported Android version (Nougat, API 24)
        minSdk = 24

        // Target API tells Play how you’ve tested/optimized
        targetSdk = 36

        // App versioning
        versionCode = 1
        versionName = "1.0"

        // Test runner for instrumentation tests
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // === Expose the Gemini key to your app code as BuildConfig.GEMINI_API_KEY ===
        // IMPORTANT: This still ships to the device (fine for learning). For production, proxy via your backend.
        buildConfigField(
            /* type   = */ "String",
            /* name   = */ "GEMINI_API_KEY",
            /* value  = */ "\"$GEMINI_API_KEY\"" // wrap in quotes to become a Java string literal
        )
    }

    buildTypes {
        release {
            // Disable code shrinking/obfuscation for now (easier debugging)
            isMinifyEnabled = false

            // Default and custom ProGuard rules if/when you enable shrinking
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        // (optional) debug config stays default
    }

    // Java compatibility (you’re writing Java 11 source/bytecode)
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // BuildConfig is on by default in modern AGP, but you can force it on if needed:
    buildFeatures { buildConfig = true }
}

dependencies {
    // --- AndroidX UI foundations ---
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation("androidx.cardview:cardview:1.0.0")

    // --- Testing ---
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // --- Networking stack for Gemini REST calls ---
    implementation("com.squareup.retrofit2:retrofit:2.11.0")           // HTTP client wrapper
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")     // JSON (Gson) converter
    implementation("com.squareup.okhttp3:okhttp:4.12.0")               // Low-level HTTP

    // Optional: add a logging interceptor for easier debugging of requests/responses
    // implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
}
