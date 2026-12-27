# Build an APK for EnhanceYT on GitHub Actions

GitHub Actions is the only place where the APK is built. Do not build an APK or AAB on your own
computer.

## Steps

1. Put this project at the root of a GitHub repository (`settings.gradle.kts` and `gradlew` at
   the root).
2. Open the repository's **Actions** tab.
3. Select **Build Android APK**.
4. Choose **Run workflow**. The workflow runs only when started by hand.
5. Wait for the run to finish. Open the run and download the **EnhanceYT-Android-APK** artifact.
6. Unzip the artifact to get the APK, copy it to the phone and install it.

## Workflow file

The workflow is `.github/workflows/android-apk.yml`. It:

- checks out the source;
- sets up Java 17 and the Android SDK (`platform-tools`, `platforms;android-36`,
  `build-tools;36.0.0`);
- checks that the release signing secrets exist, then decodes the keystore;
- runs `./gradlew --no-daemon --stacktrace :android:assembleRelease`;
- verifies the APK with `apksigner verify` (the file is signed and was not changed after
  signing);
- checks with `aapt dump badging` that the APK is not debuggable and that the application ID is
  `io.enhance.app`;
- checks that the signing certificate SHA-256 matches `EXPECTED_CERT_SHA256` when that secret is
  set;
- names the APK `EnhanceYT-<branch>.apk` and writes `SHA256SUMS.txt`;
- uploads both as the **EnhanceYT-Android-APK** artifact with a 14-day retention.

## Signing (required)

Add these repository secrets once. Every build then uses the same release key:

- `KEYSTORE_B64` — base64 of the release keystore (`.jks`)
- `KEYSTORE_PASSWORD`
- `KEY_ALIAS`
- `KEY_PASSWORD`
- `EXPECTED_CERT_SHA256` (optional, recommended) — the certificate SHA-256 printed by the first
  verified run. Later runs fail if the key changes.

Without the four signing secrets the workflow fails on purpose. A debug-signed APK is not
uploaded. Never commit a keystore, a password or any secret value.

## Permissions

The manifest asks for permissions only for features the app offers:

- `INTERNET`, `ACCESS_NETWORK_STATE` — load videos and feeds.
- `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_MEDIA_PLAYBACK`, `POST_NOTIFICATIONS`, `WAKE_LOCK` —
  background audio and media notifications.
- `MANAGE_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE` (up to Android 10) — only when the user
  picks a download folder outside the app's own storage.
- `REQUEST_INSTALL_PACKAGES` — only for the in-app update action. The user can deny it.
- `CHANGE_WIFI_MULTICAST_STATE`, `ACCESS_WIFI_STATE`, `VIBRATE`, `RECEIVE_BOOT_COMPLETED` —
  casting on the local network, haptics and new-upload alerts after restart.

## Rules

- Do not push code, start workflows or create releases without approval.
- Do not claim that an APK build passed unless the GitHub Actions run shows it.

## Google Play Protect

You cannot force Google Play Protect to trust a sideloaded app. Google decides that itself. To
lower the chance of a warning or a block:

- Build only from this workflow. It makes a release APK and signs it with your release key.
  The same key signs every update.
- Give the APK and the checksum from the same workflow run to the phone.
- If Play Protect still shows a warning, tap **More details** → **Install anyway**, or use
  **Scan app** / report the app in the Play Protect settings. Adding the app to Google Play
  Console is the only way to get a full Google verification.
- The app asks for "All files access" and "Install unknown apps" only for saving downloads to a
  chosen folder and for in-app updates. Deny them if you do not use those features.
