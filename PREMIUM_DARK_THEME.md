# TubeHaus Premium Dark-only theme

This edition fixes the app to a dark AMOLED-friendly palette. The root theme no longer follows
system appearance, offers a light theme, or applies wallpaper-derived Material You colours.
The Display settings no longer show Theme / When it's dark / Design selectors. Other display
preferences (corners, motion, text size, density, etc.) remain available.

## Changed files

- `common/src/app/tubehaus/ui/Theme.kt`: fixed premium dark color scheme; black background,
  layered charcoal surfaces, white text, and teal accent.
- `common/src/app/tubehaus/ui/App.kt`: selects the fixed theme at the app root.
- `common/src/app/tubehaus/ui/SettingsScreen.kt`: removes appearance selectors that would
  imply a light mode or allow switching away from the selected palette.

Stored appearance preferences are left intact for compatibility with existing user data, but
are ignored by this edition. The playback engine and media features are untouched.

## Build

From the project root, run:

```bash
./gradlew :android:assembleDebug
```

The generated debug APK should be under `android/build/outputs/apk/debug/`.
