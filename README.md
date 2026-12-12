# Reelog

A Kotlin Multiplatform app (Android and iOS) for keeping a personal movie diary and watchlist, built on the TMDB API.

> Work in progress.

## Tech stack

- Kotlin Multiplatform, Compose Multiplatform (Material 3)
- Ktor Client with kotlinx.serialization
- Coroutines and Flow, MVVM

## Project structure

- `shared` – shared code and UI for all platforms (`commonMain`, plus platform-specific source sets)
- `androidApp` – Android entry point
- `iosApp` – iOS entry point (Xcode project)

## Running the app

- Android: run the `androidApp` configuration in Android Studio, or `./gradlew :androidApp:assembleDebug`
- iOS: open `iosApp/iosApp.xcodeproj` in Xcode and run

## Credits

This product uses the TMDB API but is not endorsed or certified by TMDB.
