# CodeForge Academy — Zero to APK & AI Apps

**CodeForge Academy** is an offline-first Android learning app built with Kotlin and Jetpack Compose. Designed for absolute beginners, it teaches modern app development—from coding fundamentals and React to Git, GitHub Actions CI/CD, Android APK/AAB builds, AI backend architecture, and production security—using clear **Hinglish** explanations paired with standard English code syntax.

---

## Key Features

- **8-Module Structured Curriculum (28 Interactive Lessons):**
  1. **Coding Basics:** Variables, conditions, loops, functions, and project structure.
  2. **Web & App Code Structure:** HTML, CSS, JavaScript, React components, and `useState`.
  3. **Git & GitHub Mastery:** Repositories, commits, branches, push/pull, and terminal logs.
  4. **GitHub Actions & YAML Deep Dive:** CI/CD pipelines, 2-space indentation rules, runners, and secrets.
  5. **Android APK Builds:** Gradle, `AndroidManifest.xml`, permissions, and Capacitor sync flows.
  6. **AI App Architecture:** Serverless API proxies, environment secrets, JSON payloads, and rate-limit guards.
  7. **Production-Ready Apps:** Multi-screen navigation, white-screen debugging, `.jks` keystore signing, and `.aab` Play Store bundles.
  8. **Real-World App Power:** Hardware plugins, authentication security, Firestore rules, and monetization readiness.

- **Interactive Practice Lab (11 Hands-On Tools):**
  - **5-Minute Spaced Repetition Flashcards:** 20 revision cards with tap-to-flip answers, copyable snippets, and a smart re-queue system.
  - **Real Mini-App Blueprints:** Step-by-step guided builds (*Kharcha Book Expense Tracker*, *Quick Notes App*, *Chai-Style AI Chat UI*) with live interactive previews.
  - **Bug-Hunt Simulator:** Tap and fix realistic bugs across React components, GitHub Actions YAML, and AI/Firestore security files.
  - **Play Store Launch Checklist:** 14-step end-to-end release readiness tracker saved offline.
  - **Predict Output, Live Code Playground, Line-by-Line Execution Tracer, Error Log Detective, YAML Indent & Sequence Drills, Module Capstone Tasks, and Copyable Templates.**

- **Voice Exam (Viva) & Audio Support:**
  - Built-in Android Text-to-Speech (Read Aloud) for lessons and Viva prompts.
  - Speech-to-Text microphone input (`RECORD_AUDIO`) with an offline text-input fallback and instant concept-based scoring.

- **100% Offline Progress & Daily Streak:**
  - Tracks XP, user level, daily study streaks, completed lessons, mastered flashcards, lab scores, Viva best scores, and Light/Dark theme preference locally using Jetpack DataStore.

---

## Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose + Material Design 3 (Edge-to-Edge, Adaptive NavigationBar / NavigationRail)
- **State & Storage:** AndroidX ViewModel, Kotlin Coroutines & StateFlow, Jetpack DataStore Preferences
- **Speech & Audio:** Native Android `TextToSpeech` & `SpeechRecognizer`
- **Build System:** Gradle (Kotlin DSL) targeting Android SDK 36 (`minSdk = 24`)
- **CI/CD:** GitHub Actions (`.github/workflows/build-apk.yml`)

---

## Project Structure

```text
├── .github/workflows/
│   └── build-apk.yml              # CI/CD workflow for tests, Debug APK, and Release APK/AAB
├── app/
│   ├── build.gradle.kts           # App dependencies, SDK versions, and signing configs
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   └── java/com/example/
│       │       ├── MainActivity.kt
│       │       ├── data/          # Curriculum, Practice Lab, Viva, Blueprints, Repository
│       │       ├── speech/        # TextToSpeech & SpeechRecognizer manager
│       │       ├── ui/            # Material 3 theme, reusable components, and screens
│       │       └── viewmodel/     # AcademyViewModel & UI state
│       └── test/java/com/example/
│           ├── CodeForgeIntegrityAndLogicTest.kt
│           └── ExampleUnitTest.kt
├── LICENSE                        # MIT License
└── README.md
```

---

## Local Development & Testing

### Prerequisites
- JDK 17
- Android SDK (compileSdk 36)

### Run Unit & Curriculum Integrity Tests
```bash
chmod +x gradlew
./gradlew :app:testDebugUnitTest --tests "com.example.CodeForgeIntegrityAndLogicTest" --tests "com.example.ExampleUnitTest"
```

### Build Debug APK
```bash
./gradlew :app:assembleDebug
```
The compiled APK will be generated at:
`app/build/outputs/apk/debug/app-debug.apk`

---

## GitHub Actions CI/CD (APK & Release Bundle)

The repository includes an automated workflow at `.github/workflows/build-apk.yml`:

- **Every push / PR to `main`:**
  1. Sets up JDK 17 with Gradle caching.
  2. Ensures required `INTERNET` and `RECORD_AUDIO` permissions in `AndroidManifest.xml`.
  3. Generates `debug.keystore` on the runner if not present.
  4. Runs automated unit & integrity tests.
  5. Builds `app-debug.apk` and uploads it as the **`CodeForge-Academy-APK`** artifact.

- **Signed Release APK & Play Store `.aab` (`v*` tags or manual `workflow_dispatch`):**
  On any `v*` tag or GitHub Release (e.g., `v1.0.0`), the workflow builds `app-release.apk` and `app-release.aab`, uploads **`CodeForge-Academy-Release-Bundle`**, and attaches both files directly to the GitHub Release.
  - For Google Play Store uploads, add these secrets in **GitHub Repository → Settings → Secrets and variables → Actions**:
    - `KEYSTORE_BASE64`: Base64-encoded contents of your release `.jks` keystore file
    - `STORE_PASSWORD`: Keystore password
    - `KEY_PASSWORD`: Key alias password (for alias `upload`)
  - If these secrets are not yet configured, CI automatically generates a temporary signing keystore so release test builds and GitHub Releases still succeed without failing.

---

## License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.
