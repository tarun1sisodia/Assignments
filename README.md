# Android Practical Lab

A single Android app with 14 practical demonstrations. The screens are XML layouts and the behaviour is Java. The project uses Android SDK APIs without third-party Android libraries.

## Open in Android Studio

1. Clone this repository.
2. Open the repository folder in Android Studio.
3. Let Gradle sync.
4. Run the app on a phone or emulator.

Use JDK 17 and Android SDK Platform 35.

## Build on Windows

In PowerShell, from the repository root:

```powershell
.\gradlew.bat assembleDebug
```

APK output:

`app\build\outputs\apk\debug\app-debug.apk`

## Practicals

1. GUI components, fonts and colors
2. Layout managers and event listeners
3. Activity lifecycle
4. Explicit intents
5. Calculator
6. Fragment lifecycle
7. Implicit intents
8. Broadcast receiver
9. Services
10. Graphical primitives
11. SQLite database
12. Accelerometer sensor
13. Multithreading
14. GPS location

## Device requirements

- Practical 12 needs an accelerometer.
- Practical 14 needs location permission and a GPS-capable device. Testing outdoors usually gives a faster fix.
- Practical 7 opens apps installed on the device.
- Practical 9 demonstrates a started Service and logs its lifecycle to Logcat.

GitHub Actions builds the debug APK on pushes to `main`. A successful run uploads the APK as the `android-practical-lab-debug` artifact.
