

## Build an Android APK on GitHub (no powerful PC required)

1. Create a new repository on GitHub.
2. Extract this ZIP and upload **the contents of the `tubehaus-app-v3.1.0` folder** to the repository root (so `settings.gradle.kts` and `gradlew` are at the root).
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** → **Run workflow**. You can also trigger it by pushing to `main` or `master`.
5. Wait for the workflow to finish, open the successful run, and download the **TubeHaus-Android-APK** artifact from the Artifacts section.
6. Extract the downloaded artifact ZIP to get the APK, then transfer the APK to your phone and install it.

The workflow builds the release variant. If you have not configured a signing keystore, Android Gradle signs it with the debug key; this is suitable for testing, not for publishing updates under a permanent release identity. Keep any future release keystore and passwords in GitHub Actions secrets, never in the repository.
