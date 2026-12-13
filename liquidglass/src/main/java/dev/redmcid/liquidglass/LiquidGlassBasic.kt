package dev.redmcid.liquidglass

import android.graphics.Shader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

/** Internal background layer for the API 31+ real-time GPU blur treatment. */
internal fun Modifier.basicGlassBlur(): Modifier =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        then(api31BlurLayer())
    } else {
        this
    }

@RequiresApi(Build.VERSION_CODES.S)
private fun api31BlurLayer(): Modifier = Modifier.graphicsLayer {
    renderEffect = android.graphics.RenderEffect
        .createBlurEffect(18f, 18f, Shader.TileMode.CLAMP)
        .asComposeRenderEffect()
}

/** Draws a frosted glass surface with a tier-specific background and specular edge. */
@androidx.compose.runtime.Composable
internal fun GlassPanel(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    content: @androidx.compose.runtime.Composable BoxScope.() -> Unit,
) {
    val tier = LocalLiquidGlassConfig.current.tier
    val palette = LocalGlassPalette.current

    Box(
        modifier = modifier
            .shadow(if (tier == GlassTier.BASIC) 14.dp else 8.dp, shape)
            .clip(shape)
            .background(palette.surface)
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    listOf(palette.highlight, palette.overlay, palette.highlight.copy(alpha = 0.24f)),
                ),
                shape = shape,
            ),
    ) {
        if (tier == GlassTier.BASIC) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                palette.overlay,
                                palette.surface.copy(alpha = 0.10f),
                                palette.overlay,
                            ),
                        ),
                    )
                    .basicGlassBlur(),
            )
        } else {
            LiteGlassSurface(
                modifier = Modifier.fillMaxSize(),
                shape = shape,
            ) {}
        }
        content()
    }
}
