# AudioFix X6833B

A minimal Android Quick Settings tile for restarting Android's audio server with root:
`setprop ctl.restart audioserver`

## Build
Build with Android Gradle Plugin 8.7.3, Kotlin 2.0.21, JDK 17 and Android SDK 35.
Open this project in Android Studio and build the `app` debug APK, or use the included GitHub Actions workflow.

## Install and use
1. Install the generated APK.
2. Grant root access to Audio Fix Tile when APatch asks.
3. Open Android Quick Settings, tap Edit, and add **Fix Audio**.
4. Tap the tile when audio/Bluetooth gets stuck.

This project has not been device-tested. Root access and ROM policy may affect operation.
