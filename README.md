# Android Practical Lab

A single native Android application containing 14 beginner-friendly Android practicals, implemented with **Java and XML**.

## Requirements

- Android Studio (current stable)
- Android SDK Platform 35 (or the compile SDK selected by Android Studio)
- JDK 17 (bundled with Android Studio)
- Android phone with USB debugging for GPS and accelerometer testing

## Open the project

1. Clone or download this repository.
2. In Android Studio choose **Open** and select the repository root.
3. Allow Gradle sync to finish.
4. Select a phone or emulator and press **Run**.

The project uses the Android Gradle Plugin and Gradle wrapper. Android Studio may offer to install the required SDK platform/build tools.

## Practical screens

1. GUI components, fonts and colours
2. Layout managers and event listeners
3. Activity lifecycle
4. Explicit intents
5. Calculator
6. Fragment lifecycle
7. Implicit intents
8. Broadcast receiver
9. Service lifecycle
10. Graphical primitives
11. SQLite database
12. Accelerometer sensor
13. Multithreading
14. GPS location

## Build APK

From the project root:

```bash
./gradlew assembleDebug
```

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Notes

- GPS and accelerometer practicals require compatible device hardware and runtime permissions where applicable.
- The service practical is a foreground-independent started service demonstration; Android background execution restrictions apply.
- This is an educational lab project, not a production app.