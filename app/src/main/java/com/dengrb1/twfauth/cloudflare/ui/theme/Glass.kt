package com.dengrb1.twfauth.cloudflare.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp

// Blur only the decorative layer, never text or QR codes. Gradients also work before API 31.
@Composable
fun GlassBackdrop(content: @Composable () -> Unit) {
    val palette = MaterialTheme.colorScheme
    Box(Modifier.fillMaxSize().background(palette.background)) {
        Canvas(Modifier.matchParentSize().blur(14.dp)) {
            // A pair of broad, soft wave fronts give the lenses something to pick up.
            fun swell(y: Float, amplitude: Float, tint: Color) {
                val w = size.width
                val h = size.height
                val contour = Path().apply {
                    moveTo(0f, h * y)
                    cubicTo(w * .38f, h * (y - amplitude), w * .66f, h * (y + amplitude), w, h * (y - .08f))
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(contour, Brush.verticalGradient(
                    listOf(tint, tint.copy(alpha = 0f)), h * (y - .07f), h * (y + .32f),
                ))
            }
            swell(.09f, .31f, palette.primary.copy(alpha = .18f))
            swell(.71f, .43f, palette.tertiary.copy(alpha = .20f))
            swell(.91f, -.27f, palette.secondary.copy(alpha = .24f))
        }
        content()
    }
}

@Composable
fun Modifier.liquidGlass(pill: Boolean = false): Modifier {
    val palette = MaterialTheme.colorScheme
    val surface = palette.surface
    val dark = surface.luminance() < .5f
    val shape = if (pill) RoundedCornerShape(50) else RoundedCornerShape(32.dp)
    val highlight = Color.White.copy(alpha = if (dark) .36f else .98f)
    val body = if (pill) .49f else .76f
    val fill = Brush.linearGradient(listOf(
        surface.copy(alpha = .88f), surface.copy(alpha = body),
        surface.copy(alpha = body + .08f), surface.copy(alpha = .90f),
    ))
    val rim = Brush.linearGradient(
        0f to highlight, .36f to Color.White.copy(alpha = .12f),
        .67f to palette.onSurface.copy(alpha = .10f), 1f to highlight,
    )
    return shadow(if (pill) 12.dp else 8.dp, shape, ambientColor = Color(0x40213242), spotColor = Color(0x50213242))
        .clip(shape)
        .background(fill)
        .drawWithCache {
            val edge = Brush.verticalGradient(
                0f to highlight.copy(alpha = if (dark) .14f else .50f),
                .18f to Color.Transparent,
                .84f to Color.Transparent,
                1f to palette.primary.copy(alpha = .09f),
            )
            onDrawBehind { drawRect(edge) }
        }
        .border(1.dp, rim, shape)
}
