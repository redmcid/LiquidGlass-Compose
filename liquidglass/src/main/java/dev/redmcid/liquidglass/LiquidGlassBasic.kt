package dev.redmcid.liquidglass

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** Draws a translucent glass surface with a restrained shadow and specular edge. */
@androidx.compose.runtime.Composable
internal fun GlassPanel(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    innerHighlight: Boolean = false,
    content: @androidx.compose.runtime.Composable BoxScope.() -> Unit,
) {
    val tier = LocalLiquidGlassConfig.current.tier

    Box(
        modifier = modifier
            .shadow(if (tier == GlassTier.BASIC) 5.dp else 2.dp, shape)
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.92f),
                        Color.White.copy(alpha = 0.36f),
                        Color.White.copy(alpha = 0.02f),
                    ),
                    start = Offset.Zero,
                    end = Offset.Infinite,
                ),
                shape = shape,
            ),
    ) {
        LiteGlassSurface(
            modifier = Modifier.fillMaxSize(),
            shape = shape,
            enhanced = tier == GlassTier.BASIC,
            innerHighlight = innerHighlight,
            content = content,
        )
    }
}
