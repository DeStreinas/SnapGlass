# SnapGlass

A camera-first Android client with an Apple "Liquid Glass" inspired design
system, built in Kotlin + Jetpack Compose + Material 3.

## Status: Milestones 1 & 2 complete (Foundation + Design System)

### What's real and running right now
- **Project structure**: two Gradle modules — `app` (screens, nav, entry
  point) and `core-ui` (theme engine + reusable glass components), so the
  design system can be pulled into other screens/modules cleanly.
- **Navigation**: 5-tab bottom nav (Chats, Stories, Camera, Friends,
  Profile) using Navigation-Compose, camera tab rendered as an oversized
  circular shutter per Snapchat's visual hierarchy.
- **Liquid Glass design system** (`core-ui/theme` + `core-ui/components`):
  - `GlassThemeSettings` — single source of truth for mode, accent, blur
    radius, transparency, corner radius.
  - `ThemeController` — mutable state holder; any change recomposes the
    whole app instantly (no manual propagation).
  - Three modes: Liquid Glass Light, Liquid Glass Dark, AMOLED Black.
  - `Modifier.liquidGlass(...)` — the actual blur+translucency+highlight
    implementation, with a documented fallback for API < 31 (real-time
    `Modifier.blur` needs `RenderEffect`, introduced in Android 12/API 31;
    below that we compensate with a higher fill alpha so panels still read
    as frosted rather than flat).
  - `GlassCard`, `GlassTopBar`, `GlassBottomNavBar`, `GlassButton` — the
    reusable building blocks every screen is made of.
- **Live theme showcase**: open the **Profile** tab — mode switch, accent
  swatches, and transparency/blur/corner sliders all write straight into
  `ThemeController`, so you can validate the whole visual language on one
  screen before it's threaded through Chats/Stories/Friends.
- Camera tab currently shows a mock viewfinder with the floating glass
  control cluster (gallery / shutter / flip) — validates the design against
  the one screen with the heaviest transparency demands. CameraX itself is
  Milestone 3.

### Not yet built (by design, per our agreed order)
- Milestone 3: real CameraX preview, capture, recording, front/rear switch.
- Milestone 4: Chats and Stories with local demo data.
- Milestone 5: Friends list/profiles, full Profile/Account fields, settings
  persistence (the theme controller is in-memory only right now — swapping
  in DataStore for persistence is a drop-in change, noted in
  `ThemeController.kt`).
- Milestone 6: integration research — see the note below before we get there.

### Opening the project
Open the `SnapGlass/` folder directly in Android Studio (Koala or newer).
Android Studio will generate the Gradle wrapper jar on first sync — the
`gradle-wrapper.properties` here already points at Gradle 8.7, so you just
need to let Studio sync once. Minimum SDK 29 (Android 10), compiled against
SDK 34.

### A note on Milestone 6
There's no public Snapchat API for building an unofficial client, and their
Terms of Service prohibit reverse-engineered/unofficial access to a user's
account. When we get to that milestone, the legitimate paths are things
like Snap Kit (their official, limited developer platform for login/camera
features) or running SnapGlass against your own backend instead of
impersonating Snapchat's protocol — worth scoping deliberately rather than
discovering the wall mid-build.
