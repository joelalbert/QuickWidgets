# Quick Widgets

Modular Quick Settings tiles for Android.

## Tiles
- **Private DNS** – one tap switches Private DNS to your hostname and back to the previous mode (Android 9+).
- **Proton VPN** – shows VPN status and opens Proton VPN on tap.

## Setup
1. Install the APK from the GitHub Actions run (Artifacts -> QuickWidgets-apk).
2. Run once from a PC: `adb shell pm grant com.quickwidgets.app android.permission.WRITE_SECURE_SETTINGS`
3. Open the app, set your DNS hostname, then add the tiles from the Quick Settings edit screen.

## Adding a new tile
1. Create a class extending `BaseTile` (see `PrivateDnsTile.kt`).
2. Add a `<service>` block for it in `AndroidManifest.xml`.
3. Add an icon in `res/drawable`.

## Build toolchain
Gradle 9.9.4, AGP 9.5.3 (built-in Kotlin, KGP 2.5.0), JDK 27 in CI, compileSdk 36, targetSdk 35, minSdk 26.
