# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

```bash
./gradlew assembleDebug          # Build debug APK
./gradlew assembleRelease        # Build release APK
./gradlew test                   # Run unit tests
./gradlew connectedAndroidTest   # Run instrumentation tests (requires emulator/device)
./gradlew clean                  # Clean build artifacts
```

On Windows with Git Bash, prefix Gradle commands with `cmd.exe //c "gradlew.bat ..."` if `./gradlew` fails.

## Tech Stack

- **Language**: Kotlin 2.0.21
- **UI**: Jetpack Compose + Material Design 3
- **Architecture**: MVVM with StateFlow
- **HTTP**: OkHttp 4 (no Retrofit)
- **Min SDK**: 26 (Android 8.0), Target SDK: 35
- **JVM**: Java 11

## Architecture

MVVM pattern across three layers:

**UI** (`TodoScreen.kt`) — Compose UI observing `StateFlow<UiState>` from ViewModel. Renders four states: `Idle`, `Loading`, `Success(data)`, `Error(message)`.

**ViewModel** (`TodoViewModel.kt`) — Holds `UiState` as `StateFlow`; launches `viewModelScope` coroutines to fetch data; transitions state.

**Data** (`ApiClient.kt`) — Singleton OkHttp client calling the backend. Returns `Result<String>`. No DI framework; passed or accessed as a singleton.

## Backend Connection

The app calls `http://10.0.2.2:8080/endnote/random-todo` — the Android emulator's alias for `localhost` on the host machine. HTTP cleartext to this host is explicitly allowed via `app/src/main/res/xml/network_security_config.xml`.

The companion Spring Boot backend lives in a sibling repository and must be running locally for the app to function.

## Dependency Management

All dependency versions are centralized in `gradle/libs.versions.toml` (version catalog). Add new dependencies there, then reference them in `app/build.gradle.kts` via `libs.*` aliases.
