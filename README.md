# Developer Options Toggle

<img src="assets/playstore-icon.png" width="100" height="100" alt="App Icon">

Developer Options Toggle is a small Android utility for developers and power users who need quick access to Android's developer settings. It can display and toggle Developer options, USB debugging, and Wi-Fi debugging without repeatedly navigating through the system Settings app.

The app is intended for devices that you own or administer. It is a development utility, not a way to bypass application security checks. Review the security impact of enabling debugging features before using them on a daily-use device.

<img src="assets/Screenshot1.png" width="200" alt="Screenshot 1">

## Features

- Toggle Developer options from a focused Material 3 interface.
- Toggle USB debugging and Wi-Fi debugging when Developer options are enabled.
- Add a home-screen widget for one-tap Developer options changes.
- Add a separate widget that opens the system Developer options screen.
- Show permission, read, write, and system-settings errors in the UI instead of relying on Logcat.
- Use a fixed dark theme with accessible contrast and clear setting states.
- Make no network requests and require no server account.

## How it works

```text
Android UI or home-screen widget
  └── Settings.Global
        ├── DEVELOPMENT_SETTINGS_ENABLED
        ├── ADB_ENABLED
        └── adb_wifi_enabled
```

The app writes Android global settings directly on the device. It does not communicate with a remote service or upload device data.

## Requirements

- Android 10 / API 29 or newer.
- A computer with [Android Debug Bridge (ADB)](https://developer.android.com/tools/adb) installed.
- USB debugging enabled while completing the initial setup.
- JDK 17 and Android SDK Platform 37 for local development.
- Android Studio or a shell environment that can run the included Gradle Wrapper.

`WRITE_SECURE_SETTINGS` is a protected Android permission. A normal in-app permission dialog cannot grant it; the one-time ADB command below is required.

## Install and set up

### Install the APK

Download the latest APK from [GitHub Releases](https://github.com/himphen/Developer-Options-Toggle/releases/) and install it on the device:

```bash
adb install Developer-Options-Toggle-<version>.apk
```

### Grant the ADB permission

Connect the device, confirm that USB debugging is enabled, and run:

```bash
adb shell pm grant com.himphen.playground.developeroptionstoggle android.permission.WRITE_SECURE_SETTINGS
```

Open the app after the command completes. If the permission is revoked, the app enters a read-only state and explains how to grant it again.

The package/application ID changed from earlier development builds. Android treats the new ID as a separate application, so an existing installation with the old ID cannot be upgraded in place.

## Use the app

1. Open the app and review the current Developer options status.
2. Use the Developer options switch to enable or disable the master setting.
3. Use the USB debugging and Wi-Fi debugging switches when the master setting is enabled.
4. Tap **Open system settings** for the complete Android Developer options screen.
5. Long-press the home screen and add either the **Developer options** toggle widget or the **Developer settings** shortcut widget.

The app keeps the last known state when a write fails and shows a retryable error card. The toggle widget displays **UNAVAILABLE** instead of silently changing its displayed state when it cannot read or write the system setting.

## Build and install locally

Clone the repository, connect an Android device with USB debugging enabled, and run:

```bash
./gradlew clean lintDebug testDebugUnitTest assembleDebug
./gradlew installDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

You can also open the project in Android Studio and run the `app` configuration.

## Error handling

- Missing or revoked `WRITE_SECURE_SETTINGS` permission puts the app into a visible read-only state.
- Failed reads and writes are represented as UI errors with a retry action.
- A `false` result from `Settings.Global.putString()` is treated as a failed write.
- The app and widgets intentionally do not write operational errors to Logcat.
- Android device manufacturers may expose different Wi-Fi debugging behavior. Use the system Developer options screen when a setting is unavailable.

## Privacy, security, and limitations

- The app has no `INTERNET` permission and does not send data to a server.
- `WRITE_SECURE_SETTINGS` is highly privileged. Only install APKs from a source you trust.
- USB debugging and Wi-Fi debugging increase the attack surface of a device. Disable them when they are not needed.
- Global setting names and behavior can vary across Android versions and device manufacturers.
- The app does not bypass, disable, or guarantee the behavior of security controls in other applications.
- This project is designed for personal development and testing. Use it only on devices you own or administer.

## GitHub Actions and releases

Pull requests and pushes to `main` or `master` run the CI workflow. It checks lint, unit tests, and a debug build.

A release is created only when a semantic version tag such as `v1.4.0` is pushed. The release workflow builds a minified signed APK, generates a SHA-256 checksum, and uploads both files to GitHub Releases.

Repository maintainers must configure these GitHub Actions Secrets before creating a release:

- `ANDROID_KEYSTORE_BASE64`
- `ANDROID_KEYSTORE_PASSWORD`
- `ANDROID_KEY_ALIAS`
- `ANDROID_KEY_PASSWORD`

The signing keystore is decoded only in the temporary GitHub-hosted runner and is removed after the job. Store an offline backup of the keystore: losing it prevents existing installations from receiving normally signed updates.

To publish a release:

```bash
git tag v1.4.0
git push origin v1.4.0
```

Verify a downloaded artifact locally:

```bash
shasum -a 256 Developer-Options-Toggle-1.4.0.apk
```

## Contributing and support

Before opening an issue, include the Android version, device manufacturer, app version, and the safe UI error state. Do not include ADB output containing personal information, device screenshots with secrets, or signing credentials.

## Tech stack

- [Kotlin](https://kotlinlang.org/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Material 3](https://developer.android.com/develop/ui/compose/designsystems/material3)
- [Glance App Widgets](https://developer.android.com/develop/ui/compose/glance)
- Gradle Version Catalog

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).
