package dev.redmcid.liquidglass

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** A padded glass card that adapts to the active theme and rendering tier. */
@Composable
fun LiquidGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    GlassPanel(modifier = modifier, shape = shape, innerHighlight = true) {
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
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed = interactionSource.collectIsPressedAsState().value
    val scale = animateFloatAsState(
        targetValue = if (isPressed) 0.94f else 1f,
        animationSpec = spring(
            dampingRatio = 0.45f,
            stiffness = Spring.StiffnessMediumLow,
        ),
        label = "liquid-glass-button-scale",
    )
    GlassPanel(
        modifier = modifier.graphicsLayer {
            scaleX = scale.value
            scaleY = scale.value
        },
        shape = RoundedCornerShape(18.dp),
    ) {
        TextButton(
            onClick = onClick,
            enabled = enabled,
            interactionSource = interactionSource,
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
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiquidGlassSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
) {
    val palette = LocalGlassPalette.current
    Slider(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        valueRange = valueRange,
        thumb = { GlassSliderThumb(palette.isDark) },
        track = { GlassSliderTrack(palette.isDark) },
    )
}

@Composable
private fun GlassSliderTrack(isDark: Boolean) {
    Canvas(Modifier.fillMaxWidth().height(40.dp)) {
        val radius = CornerRadius(size.height / 2f)
        drawRoundRect(
            color = if (isDark) Color.Black.copy(alpha = 0.22f) else Color.White.copy(alpha = 0.12f),
            cornerRadius = radius,
        )
        drawRoundRect(
            brush = Brush.verticalGradient(
                0f to Color.White.copy(alpha = if (isDark) 0.22f else 0.5f),
                0.45f to Color.White.copy(alpha = 0.025f),
                1f to Color.White.copy(alpha = if (isDark) 0.12f else 0.3f),
            ),
            cornerRadius = radius,
            style = Stroke(width = 1.dp.toPx()),
        )
        drawRoundRect(
            brush = Brush.verticalGradient(
                0f to Color.White.copy(alpha = 0.16f),
                1f to Color.Transparent,
            ),
            topLeft = Offset(2.dp.toPx(), 2.dp.toPx()),
            size = Size(
                size.width - 4.dp.toPx(),
                size.height - 4.dp.toPx(),
            ),
            cornerRadius = CornerRadius(size.height / 2f - 2.dp.toPx()),
        )
    }
}

@Composable
private fun GlassSliderThumb(isDark: Boolean) {
    val thumbModifier = if (isDark) {
        Modifier
            .size(width = 56.dp, height = 36.dp)
            .border(1.dp, Color.White.copy(alpha = 0.6f), CircleShape)
    } else {
        Modifier.size(width = 56.dp, height = 36.dp)
    }
    Canvas(thumbModifier) {
        val radius = CornerRadius(size.height / 2f)
        drawRoundRect(
            color = if (isDark) {
                Color.White.copy(alpha = 0.35f)
            } else {
                Color(0xFF66758C).copy(alpha = 0.55f)
            },
            cornerRadius = radius,
        )
        drawRoundRect(
            brush = Brush.verticalGradient(
                0f to Color.White.copy(alpha = if (isDark) 0.2f else 0.55f),
                0.42f to Color.White.copy(alpha = 0.025f),
                1f to Color.White.copy(alpha = 0.18f),
            ),
            cornerRadius = radius,
            style = Stroke(width = 1.dp.toPx()),
        )
        drawLine(
            brush = Brush.horizontalGradient(
                0f to Color.Transparent,
                0.5f to Color.White.copy(alpha = 0.88f),
                1f to Color.Transparent,
            ),
            start = Offset(size.width * 0.2f, size.height - 1.dp.toPx()),
            end = Offset(size.width * 0.8f, size.height - 1.dp.toPx()),
            strokeWidth = 1.dp.toPx(),
        )
    }
}
