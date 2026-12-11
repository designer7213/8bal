# MINO POOL LINER — Phase 1 (No Licensing)

A Kotlin Android starter for a user-controlled visual aiming companion.

## Current scope
- Android Kotlin + Jetpack Compose
- Persian / English toggle
- Premium dark gaming UI
- Initial guide settings: enabled toggle, opacity, thickness
- Android overlay-permission settings shortcut
- GitHub Actions Debug APK workflow
- No license, subscription, payment, account, or activation flow in this version

## Important implementation status
This is a UI and build foundation. It does **not yet** implement a foreground overlay service, screen capture, ball detection, trajectory calculations, or actual drawing over another app. Granting Android overlay permission does not itself implement those features.

## Build
GitHub Actions runs on pushes to `main` and can also be started manually.

Artifact: `mino-pool-liner-debug-apk`

APK path: `app/build/outputs/apk/debug/app-debug.apk`

## Intended use and compatibility
The app is intended as a user-operated visual guide/training companion. It must not modify game files or memory, inject code, automate shots, manipulate network traffic, or bypass anti-cheat protections. Live overlay use is subject to the target game's terms and platform policies. If not permitted, use screenshot-based training mode.
