# NightModeButton

![Kotlin](https://img.shields.io/badge/Kotlin-2.5-7F52FF?logo=kotlin&logoColor=white)
![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.13.0-4285F4?logo=jetpackcompose&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green)

A **Compose Multiplatform** recreation of the popular "designer vs. developer" night mode button meme.

## Credits

This project is an adaptation (a Compose Multiplatform implementation) of the night mode button design by **[CREATOR NAME]**,
[ORIGINAL TITLE]([LINK TO ORIGINAL MATERIAL]), licensed under
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).

Changes made: the design was re-implemented from scratch in Kotlin and Compose Multiplatform.
The original creator does not endorse this project.

Original meme: [Link](https://www.youtube.com/shorts/iod_1QcZNAM)

## Demo

https://github.com/user-attachments/assets/b89738cd-9f0b-4908-bf47-bc0e2e284b55

## Features

- Sun and moon with shadow effects that give them a three-dimensional look
- Stars and clouds
- Clouds converted from an SVG file into Compose code
- Single shared codebase for all supported platforms

## Supported platforms

| Platform | Status |
| --- | --- |
| Android | Tested |
| Desktop (JVM) | Tested (macOS not tested yet) |
| Web | Tested |
| iOS | Not tested yet |

## Tech stack

- Kotlin 2.5
- Compose Multiplatform 1.13.0
- Gradle (Kotlin DSL)

## Getting started

### Requirements

- Android Studio or IntelliJ IDEA with the Kotlin Multiplatform plugin
- A JDK compatible with the project's Gradle setup
- Xcode (macOS only, required for the iOS target)

### Clone

```bash
git clone https://github.com/mostafakhoshbakht/NightModeButton.git
cd NightModeButton
```

This is a Kotlin Multiplatform project targeting Android, iOS, Web, Desktop (JVM).

* [/iosApp](./iosApp/iosApp) contains an iOS application. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- Desktop app:
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`
  - Standard run: `./gradlew :desktopApp:run`
- Web app:
  - Wasm target (faster, modern browsers): `./gradlew :webApp:wasmJsBrowserDevelopmentRun`
  - JS target (slower, supports older browsers): `./gradlew :webApp:jsBrowserDevelopmentRun`
- iOS app: open the [/iosApp](./iosApp) directory in Xcode and run it from there.

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- Desktop tests: `./gradlew :shared:jvmTest`
- Web tests:
  - Wasm target: `./gradlew :shared:wasmJsTest`
  - JS target: `./gradlew :shared:jsTest`
- iOS tests: `./gradlew :shared:iosSimulatorArm64Test`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html),
[Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/),
[Kotlin/Wasm](https://kotl.in/wasm/)…

We would appreciate your feedback on Compose/Web and Kotlin/Wasm in the public Slack channel [#compose-web](https://slack-chats.kotlinlang.org/c/compose-web).
If you face any issues, please report them on [YouTrack](https://youtrack.jetbrains.com/newIssue?project=CMP).
