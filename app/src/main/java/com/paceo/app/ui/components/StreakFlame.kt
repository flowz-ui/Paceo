package com.paceo.app.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

/** Seri uzadıkça alev kızarır: turuncu, kızıl, kırmızı. */
enum class FlameTier(
    val outer: Color,
    val inner: Color,
    val core: Color,
    val glow: Color,
    val number: Color,
) {
    Orange(Color(0xFFFF8F1F), Color(0xFFFFC93C), Color(0xFFFFF3B0), Color(0xFFFF8F1F), Color(0xFFFFC93C)),
    Ember(Color(0xFFF2561D), Color(0xFFFF9A3C), Color(0xFFFFE0A0), Color(0xFFF2561D), Color(0xFFFF9A3C)),
    Red(Color(0xFFDB2F3A), Color(0xFFFF6B3D), Color(0xFFFFC27A), Color(0xFFDB2F3A), Color(0xFFFF7A5C));

    companion object {
        fun forWeeks(weeks: Int): FlameTier = when {
            weeks >= 26 -> Red
            weeks >= 8 -> Ember
            else -> Orange
        }
    }
}

private const val OUTER_PATH =
    "M34 4C40 16 51 25 51 39C51 51 43 59 32 59C21 59 13 51 13 39C13 25 26 17 34 4Z"
private const val INNER_PATH =
    "M32 54C26 54 22.5 50 22.5 45C22.5 40 28 36 32 30C36 36 41.5 40 41.5 45C41.5 50 38 54 32 54Z"
private const val CORE_PATH =
    "M32 51C29.5 51 28 49.5 28 47.5C28 45.5 30 44.5 32 42C34 44.5 36 45.5 36 47.5C36 49.5 34.5 51 32 51Z"

@Composable
fun StreakFlame(
    tier: FlameTier,
    modifier: Modifier = Modifier.size(88.dp),
) {
    val outer = remember { PathParser().parsePathString(OUTER_PATH).toPath() }
    val inner = remember { PathParser().parsePathString(INNER_PATH).toPath() }
    val core = remember { PathParser().parsePathString(CORE_PATH).toPath() }

    val transition = rememberInfiniteTransition(label = "flame")
    val sway by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing), RepeatMode.Reverse),
        label = "sway",
    )
    val flicker by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1300, easing = LinearEasing), RepeatMode.Reverse),
        label = "flicker",
    )
    val pulse by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Reverse),
        label = "pulse",
    )

    Canvas(modifier = modifier) {
        val unit = size.minDimension / 64f

        // Arkadaki ışıma
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(tier.glow.copy(alpha = 0.25f + 0.2f * pulse), Color.Transparent),
                center = center,
                radius = size.minDimension / 2f,
            ),
            radius = size.minDimension / 2f,
        )

        withTransform({ scale(unit, unit, pivot = Offset.Zero) }) {
            withTransform({
                scale(1f + 0.03f * sway, 1f + 0.06f * sway, pivot = Offset(32f, 59f))
                rotate(-1.5f + 3f * sway, pivot = Offset(32f, 59f))
            }) {
                drawPath(outer, tier.outer)
                drawPath(outer, tier.outer, style = Stroke(width = 3f, join = StrokeJoin.Round))

                withTransform({
                    scale(1f + 0.05f * flicker, 1f + 0.08f * flicker, pivot = Offset(32f, 54f))
                }) {
                    drawPath(inner, tier.inner)
                    drawPath(inner, tier.inner, style = Stroke(width = 2.5f, join = StrokeJoin.Round))
                    drawPath(core, tier.core)
                    drawPath(core, tier.core, style = Stroke(width = 2f, join = StrokeJoin.Round))
                }
            }
        }
    }
}
