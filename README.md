# Ева — Android prototype (0.1.0)

Initial native Android project for Samsung Galaxy Tab A 10.1 (2019), model SM-T510.

## Current scope
- Kotlin + Jetpack Compose
- minSdk 30 (Android 11)
- Landscape tablet split layout, with a compact portrait fallback
- Dark gradient background, purple outlines, transparent chat panel
- Initial outfit: black T-shirt and blue jeans
- Local demo chat only; no AI connection, persistent memory, 3D model, image generation, calendar, or relationship scoring yet

## Cloud build from a tablet

The repository includes `.github/workflows/build-apk.yml`. Upload this project to a **private** GitHub repository, then open **Actions → Build Eva APK → Run workflow**. GitHub Actions builds the debug APK in the cloud; download the `eva-debug-apk` artifact from the completed workflow run. A local Android SDK or computer is not required.

The workflow uses JDK 17, Gradle 8.9, and Android SDK Platform 35. The generated debug APK is for personal testing and is not a Play Store release build.

## Important

This source project has not yet been compiled or device-tested. A successful cloud workflow is required before treating the APK as build-verified. Do not upload API keys, passwords, or signing keystores to the repository.
