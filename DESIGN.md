# EnhanceYT design

EnhanceYT uses a dark-only, Material 3-inspired design. It is light on the device and easy to read.

## Palette

| Role | Colour |
| --- | --- |
| Background | `#0B0B0B` |
| Surface | `#141414` |
| Elevated surface | `#1C1C1C` |
| Accent | `#FF0033` |
| Primary text | `#FFFFFF` |
| Secondary text | `#AAAAAA` |

There are no gradients, neon effects or heavy shadows. Surfaces are solid. Icons come from one
consistent Material icon set. Corners are rounded and spacing is regular.

## Logo

The logo is a red rounded rectangle with a white play icon. It is used in:

- the adaptive launcher icon and its monochrome (themed) version;
- the notification icon;
- the splash screen mark (`ic_splash_mark`);
- the TV banner and the store icon;
- the in-app header (`HouseMark` / `Logo` in `AppChrome.kt`).

Colours and shapes are defined in `common/src/app/enhanceyt/ui/Theme.kt` and the Android
drawables under `android/src/main/res`.

## Layout

- **Bottom navigation**: Home, Shorts, Subscriptions, Music and Library. It stays visible while
  the feed scrolls.
- **Transparent header**: On phones and tablets the status bar and toolbar are transparent. The
  feed scrolls behind them. Scrolling down slides the toolbar and the category chips away.
  Scrolling up brings them back, and the feed keeps its position.
- **Category chips**: All, New to you, Discover, Live and More.
- **Home**: video cards with 16:9 rounded thumbnails, a greeting, and a horizontal Shorts row.
- **Shorts**: its own full-screen player.
- **Settings**: the same categories as before. Display settings keep corners, motion, text size
  and density. Light theme and wallpaper colours are not offered: the app is dark-only.

## Popups

The app opens directly on Home in English. It does not show a language picker, a welcome screen,
a subscription import prompt, a Ko-fi prompt or an update notes prompt at start. These tools stay
available from Settings when the user opens them. Essential permission, security and update
dialogs stay.

## Performance choices

- The opening animation overlay was removed, so the first screen is ready at once.
- Thumbnails load lazily through Coil with a disk cache and a memory cache sized by device class.
- No blur on the home feed. Blur is limited to small podcast-cover placeholders.
- Animations use short Material motion curves.
- No new dependencies were added.
