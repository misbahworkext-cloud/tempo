# Tempo — Personal Productivity & Digital Wellbeing App

Native Android app (Kotlin + Jetpack Compose + Material 3), offline-first, no accounts, no cloud.

## Requirements
- Android Studio Ladybug (2024.2.1) or newer
- JDK 17+ (bundled with Android Studio)
- Any device/emulator on Android 8.0+ (API 26+); tested targets include Xiaomi/Redmi (MIUI 12.5/HyperOS)

## Open and run (first time)
1. Open Android Studio → **File → Open** → select this `tempo` folder.
2. Let Gradle sync finish (first sync downloads dependencies; needs internet).
3. Plug in your phone with **USB debugging** enabled (Settings → About phone → tap MIUI version 7× → Developer options → USB debugging), or start an emulator.
4. Press **Run ▶**.

## Build a debug APK from the command line
```
./gradlew assembleDebug
```
Output: `app/build/outputs/apk/debug/app-debug.apk`

## Run unit tests
```
./gradlew testDebugUnitTest
```

## Project layout (Stage 1)
```
app/src/main/java/com/misbah/tempo/
├── MainActivity.kt          # Entry screen (device info report)
├── TempoApplication.kt      # App class (Hilt dependency injection)
├── ui/theme/                # Material 3 design system (light/dark/dynamic)
└── util/DeviceInfo.kt       # Real device info + manufacturer guidance
```

## Roadmap
1. ✅ Environment setup and project creation
2. Architecture, database (Room), navigation, design system
3. Permissions and device compatibility assessment
4. Usage tracking + restriction-engine foundation
5. Blocking experience and enforcement
6. Tasks · 7. Schedules · 8. Emergency unlocks · 9. Focus sessions
10. Usage limits · 11. Analytics/calendar/search · 12. Notifications/widgets
13. Encrypted backups & diagnostics · 14. Cross-device testing & release APK
