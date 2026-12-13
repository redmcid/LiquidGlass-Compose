package dev.redmcid.liquidglass

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext

/** Rendering quality used by Liquid Glass components. */
enum class GlassTier {
    /** Selects BASIC on Android 12+ and LITE on Android 8–11. */
    AUTO,
    /** Uses layered simulated glass without GPU blur. */
    LITE,
    /** Uses stronger edge lighting and a subtle shadow; falls back to LITE below API 31. */
    BASIC,
}

/** Controls whether Liquid Glass colors follow the system or a fixed appearance. */
enum class GlassThemeMode {
    SYSTEM,
    LIGHT,
    DARK,
}

/** Options shared by all Liquid Glass components within [LiquidGlassTheme]. */
data class LiquidGlassConfig(
    val tier: GlassTier = GlassTier.AUTO,
    val themeMode: GlassThemeMode = GlassThemeMode.SYSTEM,
)

/** Resolves a requested tier without invoking APIs unavailable on older Android versions. */
fun resolveGlassTier(tier: GlassTier, sdkInt: Int = Build.VERSION.SDK_INT): GlassTier =
    when {
        tier == GlassTier.AUTO && sdkInt >= Build.VERSION_CODES.S -> GlassTier.BASIC
        tier == GlassTier.AUTO -> GlassTier.LITE
        tier == GlassTier.BASIC && sdkInt < Build.VERSION_CODES.S -> GlassTier.LITE
        else -> tier
    }

internal data class GlassPalette(
    val surface: Color,
    val overlay: Color,
    val text: Color,
    val secondaryText: Color,
    val highlight: Color,
    val accent: Color,
    val isDark: Boolean,
)

internal val LocalLiquidGlassConfig = staticCompositionLocalOf { LiquidGlassConfig() }
internal val LocalGlassPalette = staticCompositionLocalOf {
    GlassPalette(
        surface = Color.White,
        overlay = Color.White.copy(alpha = 0.22f),
        text = Color(0xFF18202D),
        secondaryText = Color(0xFF526071),
        highlight = Color.White,
        accent = Color(0xFF5067D9),
        isDark = false,
    )
}

/**
 * Provides Liquid Glass rendering and color settings to components in [content].
 *
 * BASIC gracefully degrades to LITE below API 31 and displays a brief notice.
 */
@Composable
fun LiquidGlassTheme(
    config: LiquidGlassConfig = LiquidGlassConfig(),
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val useDarkColors = when (config.themeMode) {
        GlassThemeMode.SYSTEM -> isSystemInDarkTheme()
        GlassThemeMode.LIGHT -> false
        GlassThemeMode.DARK -> true
    }
    val effectiveTier = resolveGlassTier(config.tier)

    LaunchedEffect(config.tier) {
        if (config.tier == GlassTier.BASIC && effectiveTier == GlassTier.LITE) {
            Toast.makeText(
                context,
                "Basic glass membutuhkan Android 12+. Menggunakan Lite.",
                Toast.LENGTH_SHORT,
            ).show()
        }
    }

    val palette = if (useDarkColors) {
        GlassPalette(
            surface = Color(0xFF111317),
            overlay = Color(0xFFBAC2D0).copy(alpha = 0.12f),
            text = Color(0xFFF4F7FF),
            secondaryText = Color(0xFFB7C0D2),
            highlight = Color.White,
            accent = Color(0xFF9BAEFF),
            isDark = true,
        )
    } else {
        GlassPalette(
            surface = Color.White,
            overlay = Color(0xFF40434A).copy(alpha = 0.06f),
            text = Color(0xFF18202D),
            secondaryText = Color(0xFF526071),
            highlight = Color.White,
            accent = Color(0xFF5067D9),
            isDark = false,
        )
    }
    val materialColors = if (useDarkColors) darkColorScheme() else lightColorScheme()

    CompositionLocalProvider(
        LocalLiquidGlassConfig provides config.copy(tier = effectiveTier),
        LocalGlassPalette provides palette,
    ) {
        MaterialTheme(colorScheme = materialColors, content = content)
    }
}
