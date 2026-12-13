package dev.redmcid.liquidglass

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** A padded glass card that adapts to the active theme and rendering tier. */
@Composable
fun LiquidGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    GlassPanel(modifier = modifier, shape = shape) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content,
        )
    }
}

/** A text button rendered on a frosted glass surface. */
@Composable
fun LiquidGlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit,
) {
    GlassPanel(modifier = modifier, shape = RoundedCornerShape(18.dp)) {
        TextButton(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            content = content,
        )
    }
}

/** A compact top bar with a translucent glass background. */
@Composable
fun LiquidGlassTopBar(
    title: String,
    modifier: Modifier = Modifier,
) {
    GlassPanel(modifier = modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
        Text(
            text = title,
            color = LocalGlassPalette.current.text,
            fontSize = 19.sp,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
        )
    }
}

/** A glass slider with a translucent accent and specular rim. */
@Composable
fun LiquidGlassSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
) {
    val palette = LocalGlassPalette.current
    GlassPanel(modifier = modifier, shape = RoundedCornerShape(50)) {
        Slider(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            valueRange = valueRange,
            colors = SliderDefaults.colors(
                thumbColor = palette.accent.copy(alpha = 0.84f),
                activeTrackColor = palette.accent.copy(alpha = 0.54f),
                inactiveTrackColor = palette.secondaryText.copy(alpha = 0.28f),
            ),
        )
    }
}
