package dev.redmcid.liquidglass

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape

/** Lightweight layered glass surface for Android 8–11; no GPU blur APIs are used. */
@androidx.compose.runtime.Composable
internal fun LiteGlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape,
    content: @androidx.compose.runtime.Composable BoxScope.() -> Unit,
) {
    val palette = LocalGlassPalette.current
    Box(modifier = modifier.background(palette.surface, shape)) {
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(
                            palette.highlight.copy(alpha = 0.28f),
                            palette.overlay,
                            palette.surface.copy(alpha = 0.12f),
                        ),
                    ),
                    shape,
                ),
        )
        content()
    }
}
