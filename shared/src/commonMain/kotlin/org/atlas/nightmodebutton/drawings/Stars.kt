package org.atlas.nightmodebutton.drawings

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

@Composable
fun Star(
    width: Dp,
    height: Dp = width,
    offset: DpOffset,
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    brush: Brush? = null
) {
    Canvas(
        modifier = modifier
            .size(width = width, height = height)
            .offset(x = offset.x, y = offset.y)
    ) {
        val w = size.width
        val h = size.height
        val rx = w / 2f
        val ry = h / 2f
        val cx = w / 2f
        val cy = h / 2f

        // Solid filled Gemini star shape constructed using arcTo
        val starPath = Path().apply {
            arcTo(
                rect = Rect(Offset(cx - 2 * rx, cy - 2 * ry), Size(2 * rx, 2 * ry)),
                startAngleDegrees = 0f,
                sweepAngleDegrees = 90f,
                forceMoveTo = true
            )
            arcTo(
                rect = Rect(Offset(cx - 2 * rx, cy), Size(2 * rx, 2 * ry)),
                startAngleDegrees = 270f,
                sweepAngleDegrees = 90f,
                forceMoveTo = false
            )
            arcTo(
                rect = Rect(Offset(cx, cy), Size(2 * rx, 2 * ry)),
                startAngleDegrees = 180f,
                sweepAngleDegrees = 90f,
                forceMoveTo = false
            )
            arcTo(
                rect = Rect(Offset(cx, cy - 2 * ry), Size(2 * rx, 2 * ry)),
                startAngleDegrees = 90f,
                sweepAngleDegrees = 90f,
                forceMoveTo = false
            )
            close()
        }

        if (brush != null) {
            drawPath(
                path = starPath,
                brush = brush
            )
        } else {
            drawPath(
                path = starPath,
                color = color
            )
        }
    }
}
@Composable
@Preview
fun Stars(buttonHeight: Dp = 100.dp) {
    Box(Modifier.size((2.5*buttonHeight.value).dp, buttonHeight)){
        Star(width =15.dp,offset = DpOffset(135.dp,25.dp))
        Star(width =10.dp,offset = DpOffset(120.dp,80.dp))
        Star(width =4.dp,offset = DpOffset(100.dp,55.dp))
        Star(width =15.dp,offset = DpOffset(20.dp,20.dp))
        Star(width =10.dp,offset = DpOffset(48.dp,55.dp))
        Star(width =8.dp,offset = DpOffset(80.dp,80.dp))
        Star(width =4.dp,offset = DpOffset(20.dp,65.dp))
        Star(width =4.dp,offset = DpOffset(70.dp,25.dp))
    }
}