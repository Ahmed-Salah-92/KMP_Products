# KMP_Products

A Kotlin Multiplatform project targeting Android, iOS, and Desktop (JVM) that demonstrates loading and displaying a list of products with infinite scrolling.

## Project Structure

* [/composeApp](./composeApp/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./composeApp/src/commonMain/kotlin) is for code that's common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple's CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./composeApp/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./composeApp/src/jvmMain/kotlin)
    folder is the appropriate location.

* [/iosApp](./iosApp/iosApp) contains iOS applications. Even if you're sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

## Features

- Cross-platform UI built with Compose Multiplatform
- Product list display with network data fetching
- Infinite scroll pagination
- Loading indicators
- Shared networking logic across platforms

## Architecture

The app follows a modern architecture approach:
- ViewModel pattern for UI state management
- Ktor client for network requests
- Kotlinx Serialization for JSON parsing
- Compose for declarative UI

## Getting Started

### Prerequisites
- Android Studio Arctic Fox or newer
- Xcode 13+ (for iOS build)
- JDK 11+

### Building the Project

**Android:**
```
./gradlew :composeApp:assembleDebug
```

**iOS:**
Open the `iosApp` directory in Xcode and run the project.

**Desktop:**
```
./gradlew :composeApp:run
```
### Video Demo
Watch the demo of the KMP_Products application showcasing product loading and infinite scrolling on both mobile and desktop platforms.
![KMP_Products Demo on Mobile]()
![KMP_Products Demo on Desktop]()


Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
