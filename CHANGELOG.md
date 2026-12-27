# Changelog

All notable changes to EnhanceYT are listed here.

## 3.2.0 — UI/UX redesign

### Branding
- New logo: a red rounded rectangle with a white play icon, used for the launcher icon, the adaptive icon (including the themed monochrome icon), the notification icon, the TV banner, the splash screen and the in-app header.
- The app is named **EnhanceYT**. The package name and application ID stay the same.
- Removed old branding from the UI, resources, store listing text and documentation.

### Design
- Dark-only Material 3 palette: background `#0B0B0B`, surface `#141414`, elevated surface `#1C1C1C`, accent `#FF0033`, primary text `#FFFFFF`, secondary text `#AAAAAA`.
- No gradients, neon or heavy shadows. Solid surfaces, consistent Material icons, clean type and rounded corners.
- Video cards use 16:9 thumbnails with a rounded frame.
- Home has a horizontal Shorts row between the video cards.
- The bottom bar always shows five destinations: Home, Shorts, Subscriptions, Music and Library.

### Header and scrolling
- Edge-to-edge layout with a transparent status bar and toolbar.
- On phones and tablets the header and category chips float over the feed. Content scrolls behind them.
- Scrolling down hides the toolbar and chips. Scrolling up shows them again. The feed position does not change.
- Category chips: All, New to you, Discover, Live and More.
- The bottom navigation stays visible at all times.
- Removed the opening animation overlay for a faster cold start.

### Removed popups
- The app opens directly on Home in English.
- Removed the first-run language picker.
- Removed the automatic subscription import / welcome screen.
- Removed the automatic Ko-fi support popup. Ko-fi is still available in Settings → About.
- Removed the automatic "What's new" popup after updates. It is still available in Settings → About.
- Removed the automatic Discord invitation. Import, update and permission dialogs stay where needed.

### Music tab and Now Playing
- New Music greeting: brand label, large time-of-day greeting and a short subtitle.
- Cleaner section headings and spacing on the Music tab.
- Now Playing uses solid dark surfaces instead of gradients.
- Cleaner lyrics card with a clear "Open" action.
- Full lyrics open on a dark background with larger, easier-to-read lines.
- Better tabs for Next songs and Lyrics, and a clearer top bar.
- Slightly larger cover corners and calmer paused state.

### Cleanup and performance
- Updated README, CHANGELOG, design notes, GitHub Actions build guide and store listing text.
- Kept the existing playback, subscriptions, library, recommendation, sync and import/export features and user data.
- Kept lightweight image caching and lazy loading. No new dependencies were added.
