# VillaMarket

Android app for browsing and selling villas. Mobile companion to the VillaWalk web app.

## Tech stack
- Kotlin
- Jetpack Compose (Material 3)

Planned: MVVM, Navigation Compose, Room, Firebase, Google Maps Compose.

## Current state
- Welcome screen (app name, tagline, "Browse villas" button)
- Teal light theme

## Run
Open the folder in Android Studio and run the `app` configuration, or build from a terminal:

```
./gradlew assembleDebug
```

Requires the Android SDK (API 35). `local.properties` is machine-specific and not committed.

## Project structure
```
app/src/main/java/com/villamarket/app/
  MainActivity.kt
  ui/theme/Theme.kt
  ui/welcome/WelcomeScreen.kt
```
