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
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.unit.dp

/** Lightweight layered glass surface for Android 8–11; no GPU blur APIs are used. */
@androidx.compose.runtime.Composable
internal fun LiteGlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape,
    enhanced: Boolean = false,
    innerHighlight: Boolean = false,
    content: @androidx.compose.runtime.Composable BoxScope.() -> Unit,
) {
    val palette = LocalGlassPalette.current
    val surfaceAlpha = if (palette.isDark) 0.24f else 0.13f
    Box(modifier = modifier.clip(shape).background(palette.surface.copy(alpha = surfaceAlpha))) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(
                Brush.verticalGradient(
                    0f to palette.highlight.copy(
                        alpha = if (enhanced) 0.24f else if (palette.isDark) 0.16f else 0.28f,
                    ),
                    0.12f to Color.White.copy(alpha = if (palette.isDark) 0.04f else 0.12f),
                    0.5f to Color.Transparent,
                    0.88f to palette.overlay.copy(alpha = 0.14f),
                    1f to palette.highlight.copy(alpha = if (palette.isDark) 0.08f else 0.18f),
                ),
            )
            drawRect(
                Brush.radialGradient(
                    colors = listOf(
                        Color.White.copy(alpha = if (palette.isDark) 0.12f else 0.22f),
                        Color.Transparent,
                    ),
                    center = Offset(size.width * 0.12f, size.height * 0.08f),
                    radius = size.minDimension * 0.8f,
                ),
            )
            if (innerHighlight && !enhanced) {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.18f),
                            Color.Transparent,
                        ),
                        start = Offset.Zero,
                        end = Offset(size.width * 0.68f, size.height * 0.62f),
                    ),
                )
            }
        }
        GlassEdgeOverlay(shape, Modifier.fillMaxSize(), enhanced)
        content()
    }
}

@androidx.compose.runtime.Composable
internal fun GlassEdgeOverlay(
    shape: Shape,
    modifier: Modifier = Modifier,
    enhanced: Boolean = false,
) {
    val palette = LocalGlassPalette.current
    Canvas(modifier) {
        if (size.width <= 0f || size.height <= 0f) return@Canvas

        val outline = shape.createOutline(size, layoutDirection, this)
        val borderAlpha = if (enhanced) 0.92f else if (palette.isDark) 0.72f else 0.78f
        val edgeBrush = Brush.linearGradient(
            0f to palette.highlight.copy(alpha = borderAlpha),
            0.42f to Color.White.copy(alpha = 0.28f),
            0.74f to palette.highlight.copy(alpha = 0.5f),
            1f to Color.White.copy(alpha = 0.94f),
        )
        drawShapeOutline(outline, edgeBrush, Stroke(width = 1.dp.toPx()))
        val innerInset = safeInnerRimInset(size.width, size.height, 1.5.dp.toPx())
        if (innerInset > 0f) {
            inset(innerInset) {
                val innerAlpha = if (enhanced) 0.32f else if (palette.isDark) 0.14f else 0.25f
                drawShapeOutline(
                    shape.createOutline(size, layoutDirection, this),
                    Brush.linearGradient(
                        listOf(
                            Color.White.copy(alpha = innerAlpha),
                            Color.White.copy(alpha = innerAlpha),
                        ),
                    ),
                    Stroke(width = 0.7.dp.toPx()),
                )
            }
        }
        val glintY = size.height - 1.dp.toPx()
        drawLine(
            brush = Brush.horizontalGradient(
                0f to Color.Transparent,
                0.32f to Color.White.copy(alpha = 0.28f),
                0.5f to Color.White.copy(alpha = 0.98f),
                0.68f to Color.White.copy(alpha = 0.28f),
                1f to Color.Transparent,
                startX = size.width * 0.24f,
                endX = size.width * 0.76f,
            ),
            start = Offset(size.width * 0.24f, glintY),
            end = Offset(size.width * 0.76f, glintY),
            strokeWidth = 1.dp.toPx(),
            cap = StrokeCap.Round,
        )
    }
}

internal fun safeInnerRimInset(width: Float, height: Float, requestedInset: Float): Float =
    minOf(requestedInset, width / 4f, height / 4f).coerceAtLeast(0f)

private fun DrawScope.drawShapeOutline(
    outline: Outline,
    brush: Brush,
    style: Stroke,
) {
    when (outline) {
        is Outline.Rectangle -> drawRect(
            brush = brush,
            topLeft = outline.rect.topLeft,
            size = outline.rect.size,
            style = style,
        )
        is Outline.Rounded -> drawPath(
            path = Path().apply { addRoundRect(outline.roundRect) },
            brush = brush,
            style = style,
        )
        is Outline.Generic -> drawPath(
            path = outline.path,
            brush = brush,
            style = style,
        )
    }
}
