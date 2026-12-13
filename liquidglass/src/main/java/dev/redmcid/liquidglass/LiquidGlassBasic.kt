package dev.redmcid.liquidglass

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** Draws a translucent glass surface with a restrained shadow and specular edge. */
@androidx.compose.runtime.Composable
internal fun GlassPanel(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    content: @androidx.compose.runtime.Composable BoxScope.() -> Unit,
) {
    val tier = LocalLiquidGlassConfig.current.tier

    Box(
        modifier = modifier
            .shadow(if (tier == GlassTier.BASIC) 5.dp else 2.dp, shape)
    ) {
        LiteGlassSurface(
            modifier = Modifier.fillMaxSize(),
            shape = shape,
            enhanced = tier == GlassTier.BASIC,
            content = content,
        )
    }
}
