<div align="center">

# EnhanceYT

**A fast, dark video app with a clean Material 3 design.**

No account, no Google sign-in, no tracking. EnhanceYT talks to YouTube directly and keeps your
subscriptions, history and playlists on your device.

</div>

## Design

EnhanceYT uses a dark-only Material 3-inspired look:

- Background `#0B0B0B`, surface `#141414`, elevated surface `#1C1C1C`
- Accent `#FF0033`, primary text `#FFFFFF`, secondary text `#AAAAAA`
- Logo: a red rounded rectangle with a white play icon
- No gradients, neon or heavy shadows. Solid surfaces and consistent Material icons.
- 16:9 video cards with rounded thumbnails, plus a horizontal Shorts row on Home.
- Five bottom destinations: Home, Shorts, Subscriptions, Music and Library.

The status bar and toolbar are transparent. On phones and tablets the feed scrolls behind them.
Scrolling down hides the toolbar and the category chips (All, New to you, Discover, Live and
More). Scrolling up shows them again, and the feed keeps its position. The bottom navigation
always stays visible.

The app opens directly on Home in English. It shows no startup language picker, no welcome or
import screen, and no Ko-fi or update prompt. Those tools stay available in Settings. Permission,
security and update dialogs still appear when they are needed.

More details: [DESIGN.md](DESIGN.md) and [CHANGELOG.md](CHANGELOG.md).

## Features

- **Offline downloads** — save a video in the quality you pick and watch it without internet
  (Library → Downloads).
- **Home that learns on your device** — built from videos related to what you watched, new
  uploads from subscriptions and topics you like. Settings → *What EnhanceYT learned about you*
  shows every score and lets you change or wipe it.
- **Shorts** — with their own engine that learns from skips, finishes, loops and likes.
- **Subscriptions without an account** — from each channel's public feed, with optional groups.
  Import from YouTube (Google Takeout), NewPipe, FreeTube, Invidious, PocketTube or OPML.
- **A real player** — adaptive quality up to 4K/8K (AV1, VP9, H.264), captions with
  auto-translate, speed, resume where you stopped, background play, picture-in-picture, and
  opening YouTube links.
- **Comments beside the video** — in a side panel on tablets, under the video on phones, while
  the video keeps playing.
- **Calm mode and Focus** — hide thumbnails, comments, Shorts or related videos, or turn off
  feeds, each on its own.
- **Optional sync** — connect your own EnhanceYT server in Settings to share subscriptions,
  history, playlists and (if you turn it on) recommendations across devices.
- **Your data moves freely** — export an EnhanceYT backup, Invidious, CSV or OPML.
- **Android TV / Google TV** — the same APK works on TVs with remote navigation. Android Auto is
  included for audio playback.

## Install (Android)

EnhanceYT supports Android 8.0 and newer. Install the APK from the GitHub Releases page, or from
the artifact of a GitHub Actions run. The app tells you when a new version is out.

## Build

**Do not build APK or AAB files on your computer.** GitHub Actions is the only build environment.

- APK workflow: `.github/workflows/android-apk.yml`
  - Open **Actions** → **Build Android APK** → **Run workflow**.
  - Download the **EnhanceYT-Android-APK** artifact when the run passes.
- Release workflow (all platforms, tagged builds): `.github/workflows/build.yml`.

See [GITHUB_APK_BUILD.md](GITHUB_APK_BUILD.md) for details and the secret names used for
release signing. Never put signing keys or passwords in the repository.

Non-packaging checks, such as compiling Kotlin or running unit tests, are allowed locally.

## How it works

The shared engine (`common/src/app/enhanceyt/engine`) calls YouTube's InnerTube API directly.
The Android app uses Jetpack Compose and Media3 (ExoPlayer). The desktop app compiles the same
Kotlin sources with Compose for Desktop and uses libmpv. Videos come straight from YouTube to
the device; nothing is sent to a server unless you connect your own EnhanceYT server in Settings.

## Disclaimer

EnhanceYT is independent, free, open-source software. It is not affiliated with, endorsed by or
sponsored by YouTube or Google. "YouTube" is a trademark of Google LLC.

- EnhanceYT does not host, store or distribute any videos. They come from YouTube to your device.
- Downloaded videos are for your own personal viewing. Their copyright belongs to their owners.
- The app is provided "as is", without warranty of any kind, as the license states.
- The app talks only to YouTube (for videos), GitHub (to check for updates) and, if you connect
  one, your own EnhanceYT server.

## License

GPL-3.0.

The Pretendard font (`common/fonts`) is copyright (c) 2021 Kil Hyung-jin
(https://github.com/orioncactus/pretendard), under the SIL Open Font License 1.1. See
`common/fonts/Pretendard-OFL.txt`.
