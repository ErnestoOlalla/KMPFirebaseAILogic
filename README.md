# Firebase AI Logic in KMP

A production-oriented **Kotlin Multiplatform** example that integrates **Firebase AI Logic** on Android and iOS through a shared Clean Architecture core.

This project demonstrates a practical strategy for Firebase services that do not provide an official KMP SDK: keep business logic in `commonMain` and delegate SDK calls to native platform bridges.

## What This Project Shows

- Wrapper Pattern + Dependency Injection (Koin)
- Shared business logic in `commonMain`
- Native Firebase AI Logic bridges for Android and iOS
- Clean Architecture (`data`, `domain`, `presentation`)
- MVI-style interaction (intents + immutable UI state)

## Why This Architecture

The shared layer depends on stable abstractions, while each platform owns the Firebase SDK implementation details.

This gives you:

- Better testability of domain and presentation logic
- Clear separation of concerns
- Easier provider replacement in the future
- Cleaner long-term maintenance as SDKs evolve

## Architecture

### Layers

- `presentation`
  - Shared `FirebaseAiLogicViewModel`
  - UI state + intents
- `domain`
  - `RunPromptUseCase`
  - Repository interfaces
- `data`
  - Repository implementation
  - Native bridge contract

### Flow

```text
UI intent -> Shared ViewModel -> UseCase -> Repository -> Native Bridge -> Firebase AI Logic
                                                              -> response -> UI state
```

## Project Structure

```text
shared/
  src/commonMain/kotlin/com/alikindoi/firebase/ailogic/
    data/
    domain/
    presentation/
    di/
    SharedApp.kt
    FirebaseAiLogicConfig.kt
    SharedViewModelProvider.kt

composeApp/
  src/androidMain/kotlin/com/alikindoi/firebase/ailogic/
    bridge/FirebaseAiLogicServiceImpl.kt

iosApp/
  iosApp/
    FirebaseAiLogicServiceImpl.swift
    KMPObservableViewModel.swift
    ContentView.swift
    iOSApp.swift
```

## Shared Model Configuration

Model selection is centralized in:

- `shared/src/commonMain/kotlin/com/alikindoi/firebase/ailogic/FirebaseAiLogicConfig.kt`

Change `modelName` once and both Android + iOS use the same model.

## Firebase AI Logic Integration

- Android bridge uses native Firebase AI Logic SDK in Kotlin.
- iOS bridge uses native Firebase AI Logic SDK in Swift.
- Shared code does not import platform Firebase SDK APIs directly.

## Run the Project

### 1. Firebase configuration

Add your Firebase app config files:

- Android: `composeApp/google-services.json`
- iOS: `iosApp/iosApp/GoogleService-Info.plist`

### 2. Build Android

```bash
./gradlew :composeApp:assembleDebug
```

### 3. Build shared iOS framework

```bash
./gradlew :shared:linkDebugFrameworkIosSimulatorArm64
```

### 4. Run iOS app

Open `iosApp/iosApp.xcodeproj` in Xcode and run the `iosApp` scheme.
