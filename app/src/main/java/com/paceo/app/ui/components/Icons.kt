package com.paceo.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.paceo.app.ui.theme.PaceoColors

/** Hafta dairesi: tamamlandıysa turuncu ve beyaz tik, değilse kesikli sarı çember. */
@Composable
fun WeekDot(
    done: Boolean,
    modifier: Modifier = Modifier.size(40.dp),
) {
    Canvas(modifier = modifier) {
        if (done) {
            drawCircle(PaceoColors.Orange)
            val tick = Path().apply {
                moveTo(size.width * 0.25f, size.height * 0.53f)
                lineTo(size.width * 0.42f, size.height * 0.69f)
                lineTo(size.width * 0.76f, size.height * 0.32f)
            }
            drawPath(
                tick,
                Color.White,
                style = Stroke(
                    width = size.width * 0.1f,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                ),
            )
        } else {
            val stroke = 3.dp.toPx()
            drawCircle(
                color = PaceoColors.Yellow,
                radius = size.minDimension / 2f - stroke / 2f,
                style = Stroke(
                    width = stroke,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)),
                ),
            )
        }
    }
}

/** Dondurma hakkı simgesi: kalın mavi kar tanesi. */
@Composable
fun SnowflakeIcon(modifier: Modifier = Modifier.size(22.dp)) {
    Canvas(modifier = modifier) {
        val c = center
        val r = size.minDimension / 2f * 0.85f
        for (i in 0 until 3) {
            rotate(degrees = 60f * i, pivot = c) {
                drawLine(
                    color = PaceoColors.Sky,
                    start = Offset(c.x, c.y - r),
                    end = Offset(c.x, c.y + r),
                    strokeWidth = size.minDimension * 0.12f,
                    cap = StrokeCap.Round,
                )
            }
        }
        drawCircle(Color(0xFFE8FAFF), radius = size.minDimension * 0.1f)
    }
}
