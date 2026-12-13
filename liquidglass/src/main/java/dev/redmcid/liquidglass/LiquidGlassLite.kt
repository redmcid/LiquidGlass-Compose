package dev.redmcid.liquidglass

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

/** Lightweight layered glass surface for Android 8–11; no GPU blur APIs are used. */
@androidx.compose.runtime.Composable
internal fun LiteGlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape,
    content: @androidx.compose.runtime.Composable BoxScope.() -> Unit,
) {
    val palette = LocalGlassPalette.current
    Box(modifier = modifier.clip(shape).background(palette.surface.copy(alpha = 0.06f))) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(
                Brush.verticalGradient(
                    0f to palette.highlight.copy(alpha = 0.12f),
                    0.46f to Color.White.copy(alpha = 0.015f),
                    0.82f to palette.overlay.copy(alpha = 0.035f),
                    1f to palette.highlight.copy(alpha = 0.07f),
                ),
            )
        }
        GlassEdgeOverlay(shape, Modifier.fillMaxSize())
        content()
    }
}

@androidx.compose.runtime.Composable
internal fun GlassEdgeOverlay(
    shape: Shape,
    modifier: Modifier = Modifier,
) {
    val palette = LocalGlassPalette.current
    Canvas(modifier) {
        val outline = shape.createOutline(size, layoutDirection, this)
        val edgeBrush = Brush.linearGradient(
            0f to palette.highlight.copy(alpha = 0.72f),
            0.48f to Color.White.copy(alpha = 0.28f),
            0.78f to palette.highlight.copy(alpha = 0.46f),
            1f to Color.White.copy(alpha = 0.82f),
        )
        val edgeStyle = Stroke(width = 1.2.dp.toPx())
        when (outline) {
            is Outline.Rectangle -> drawRect(
                brush = edgeBrush,
                topLeft = outline.rect.topLeft,
                size = outline.rect.size,
                style = edgeStyle,
            )
            is Outline.Rounded -> drawPath(
                path = Path().apply { addRoundRect(outline.roundRect) },
                brush = edgeBrush,
                style = edgeStyle,
            )
            is Outline.Generic -> drawPath(
                path = outline.path,
                brush = edgeBrush,
                style = edgeStyle,
            )
        }
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(Color.White.copy(alpha = 0.16f), Color.Transparent),
                center = Offset(size.width * 0.5f, size.height * 0.98f),
                radius = size.width * 0.38f,
            ),
        )
        drawLine(
            brush = Brush.horizontalGradient(
                0f to Color.Transparent,
                0.35f to Color.White.copy(alpha = 0.18f),
                0.5f to Color.White.copy(alpha = 0.9f),
                0.65f to Color.White.copy(alpha = 0.18f),
                1f to Color.Transparent,
                startX = size.width * 0.3f,
                endX = size.width * 0.7f,
            ),
            start = Offset(size.width * 0.3f, size.height - 0.8.dp.toPx()),
            end = Offset(size.width * 0.7f, size.height - 0.8.dp.toPx()),
            strokeWidth = 1.5.dp.toPx(),
            cap = StrokeCap.Round,
        )
    }
}
