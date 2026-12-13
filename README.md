# LiquidGlass-Compose

A 100% Kotlin Jetpack Compose theme and component library with an interactive
showcase app. The library supports Android 8.0 (API 26) and newer, with
automatic Lite rendering on Android 8–11 and GPU-backed Basic rendering on
Android 12+.

## Modules

- `:liquidglass` — theme configuration and reusable glass components.
- `:app` — interactive demo with tier and appearance selectors.

## Use the library

Add `implementation(project(":liquidglass"))` to a Compose Android module, then
wrap the UI in `LiquidGlassTheme`:

```kotlin
LiquidGlassTheme(
    config = LiquidGlassConfig(
        tier = GlassTier.AUTO,
        themeMode = GlassThemeMode.SYSTEM,
    ),
) {
    LiquidGlassCard {
        Text("Frosted glass")
    }
}
```

`AUTO` selects `BASIC` on API 31+ and `LITE` on API 26–30. Explicitly selecting
`BASIC` below API 31 falls back to `LITE` and shows a brief notice. Available
components include `LiquidGlassCard`, `LiquidGlassButton`, `LiquidGlassTopBar`,
and `LiquidGlassSlider`.

## Build

With Android SDK 35 and Gradle 8.9 installed:

```shell
gradle :app:assembleDebug :liquidglass:testDebugUnitTest
```

The app's ABI split configuration produces `arm64-v8a`, `armeabi-v7a`, and
universal debug APKs. GitHub Actions builds these on pushes, pull requests, or
manual dispatch and uploads them as the `liquid-glass-debug-apks` artifact.
