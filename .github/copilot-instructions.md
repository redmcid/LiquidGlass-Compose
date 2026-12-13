# GitHub Copilot Instructions — Compose LiquidGlass

## Project Overview
This is a 100% Kotlin, Jetpack Compose UI theme and component library + showcase demo app implementing a **Liquid Glass** aesthetic with full backward compatibility down to **Android 8.0 (API 26)**.

## Strict Technical Rules
1. **Android 8.0+ (API 26) Compatibility (Zero Force Close):**
   - `minSdk` MUST remain `26`.
   - NEVER call Android 12+ (`API 31+`) APIs such as `RenderEffect`, `Modifier.blur()`, or `dynamicLightColorScheme` / `dynamicDarkColorScheme` without an explicit `if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)` guard and a safe API 26 fallback.
   - Always test and verify that choosing the `BASIC` tier on an Android 8–11 device degrades gracefully or warns safely instead of throwing `NoSuchMethodError` or `VerifyError`.

2. **Two-Tier Glass Architecture (`LITE` vs `BASIC`):**
   - **`BASIC` Tier (Android 12+ / API 31+):** Uses GPU `RenderEffect` blur, translucent frosted tint, specular edge highlights, and soft shadows.
   - **`LITE` Tier (Android 8–11 / API 26–30):** Uses high-performance simulated glassmorphism (layered semi-transparent backgrounds, crisp diagonal specular highlight borders, and subtle elevation) with zero heavy GPU blur so older devices run at smooth 60fps.
   - **`AUTO` Mode:** Automatically selects `BASIC` on API 31+ and `LITE` on API 26–30.

3. **Theme & Visual Polish:**
   - All components (`LiquidGlassCard`, `LiquidGlassButton`, `LiquidGlassTopBar`) must support **Light Mode** (milky bright frosted glass with dark legible text) and **Dark Mode** (smoky dark translucent glass with crisp light text).
   - Keep code modular, clean, and well-documented with KDoc comments so other developers can easily read and reuse it.
   
