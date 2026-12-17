# Persistent Bottom Sheet (PersistenceBT)

A small Android application demonstrating a **persistent bottom sheet** with Jetpack Compose and Material 3. The sheet keeps course details and lecture notes available while the main screen remains visible.

## Features

- Material 3 `BottomSheetScaffold` with a rounded, persistent sheet.
- Expand and collapse controls driven by the bottom-sheet state.
- Sample course and lecture outline content.
- Play/Pause demo interaction in the sheet.
- Light/dark theme support and Android 12+ dynamic colors.
- Compose UI tests and a GitHub Actions build pipeline.

> This is an educational UI demonstration. The Play/Pause control changes its demo state; it does not stream or play real media.

## Tech stack

- Kotlin
- Jetpack Compose
- Material 3
- Gradle Kotlin DSL
- JUnit 4 and Compose UI testing

## Requirements

- Android Studio with support for the project's Android Gradle Plugin.
- JDK 21.
- Android SDK Platform 35 and Build Tools 35.0.0.

## Run locally

1. Clone the repository:
   ```bash
   git clone https://github.com/Naveen022004/PersistenceBT.git
   cd PersistenceBT
   ```
2. Open the project folder in Android Studio and allow Gradle sync to finish.
3. Connect an Android device with USB debugging enabled, or start an emulator.
4. Run the **app** configuration.

You can also build from a terminal:

```bash
# Windows PowerShell
.\\gradlew.bat assembleDebug

# macOS / Linux
./gradlew assembleDebug
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Verification

```bash
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
./gradlew assembleRelease bundleRelease
./gradlew connectedDebugAndroidTest
```

The last command requires a running Android emulator or connected device. GitHub Actions runs the debug and release builds, JVM unit tests, lint, and compiles the Compose UI test APK. Run the instrumented UI tests locally on an emulator or connected device with the final command.

## Project structure

```text
app/
  src/main/
    java/com/example/persistancebt/
      MainActivity.kt
      ui/theme/
    res/
  src/test/        # local JVM tests
  src/androidTest/ # Compose UI and device tests
gradle/
  wrapper/
.github/workflows/
  android-ci.yml
```

## Notes

- The application ID is `com.example.persistancebt` (the existing package name is retained to avoid breaking installs).
- Release builds are currently unsigned. Configure a private signing key through secure GitHub Actions secrets before Play Store distribution.
- The repository's default branch is `main`; development improvements are made on feature branches and proposed through pull requests.
