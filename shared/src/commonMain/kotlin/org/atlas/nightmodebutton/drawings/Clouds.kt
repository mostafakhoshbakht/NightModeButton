package org.atlas.nightmodebutton.drawings

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private var _Cloud: ImageVector? = null
val CloudVector: ImageVector
    get() {
        if (_Cloud != null) return _Cloud!!
        
        _Cloud = ImageVector.Builder(
            name = "Cloud",
            defaultWidth = 262.dp,
            defaultHeight = 170.dp,
            viewportWidth = 600f,
            viewportHeight = 500f
        ).apply {
            path(
                fill = SolidColor(Color.White.copy(alpha = 0.75f))
            ) {
                moveTo(579f, 290.8f)
                arcToRelative(14f, 14f, 0f, false, false, -3.3f, -8.9f)
                curveTo(582f, 277.5f, 586f, 270.7f, 586f, 263f)
                curveToRelative(0f, -13.3f, -12.1f, -24f, -27f, -24f)
                arcToRelative(30f, 30f, 0f, false, false, -10f, 1.7f)
                curveToRelative(-5.4f, -7.8f, -13.3f, -12.7f, -22.1f, -12.7f)
                curveToRelative(-11.3f, 0f, -21.2f, 8.2f, -26.2f, 20.2f)
                arcToRelative(22.4f, 22.4f, 0f, false, false, -13.4f, -4.6f)
                curveToRelative(-14.4f, 0f, -26f, 14.3f, -26f, 31.9f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 0.1f, 0.5f)
                curveToRelative(-5.3f, -5.9f, -12.4f, -9.6f, -20.3f, -9.6f)
                curveToRelative(-16f, 0f, -29f, 15.1f, -29f, 33.7f)
                curveToRelative(0f, 1.2f, 0.1f, 2.5f, 0.2f, 3.7f)
                arcToRelative(42.6f, 42.6f, 0f, false, false, -12.6f, -1.9f)
                curveToRelative(-9.1f, 0f, -17.2f, 2.8f, -23f, 7.2f)
                arcTo(30f, 30f, 0f, false, false, 330f, 334f)
                arcToRelative(31f, 31f, 0f, false, false, 0.5f, 5.4f)
                arcToRelative(23.4f, 23.4f, 0f, false, false, -6.5f, 15.9f)
                curveToRelative(0f, 14.6f, 14.4f, 26.5f, 32.1f, 26.5f)
                curveToRelative(10.1f, 0f, 19.1f, -3.8f, 25f, -9.8f)
                curveToRelative(7.4f, 11.4f, 23.6f, 19.4f, 42.4f, 19.4f)
                arcToRelative(60.8f, 60.8f, 0f, false, false, 18.9f, -2.9f)
                curveToRelative(7.8f, 5.9f, 19.1f, 9.5f, 31.6f, 9.5f)
                curveToRelative(17.6f, 0f, 32.6f, -7.1f, 39.2f, -17.3f)
                arcToRelative(30.9f, 30.9f, 0f, false, false, 8f, 1.1f)
                curveToRelative(15.6f, 0f, 28.5f, -12.1f, 31f, -28f)
                arcToRelative(30f, 30f, 0f, false, false, 18.9f, -50.1f)
                curveTo(575.9f, 300.6f, 579f, 295.9f, 579f, 290.8f)
                close()
            }
        }.build()
        
        return _Cloud!!
    }
@Preview
@Composable
fun Clouds(modifier: Modifier = Modifier,buttonHeight: Dp = 200.dp) {
    val dimensionsRatio = buttonHeight.value/100f
    Box(){
        Image(
            imageVector = CloudVector,
            contentDescription = null,
            modifier = modifier.size((250*dimensionsRatio).dp, (100*dimensionsRatio).dp).offset((-150*dimensionsRatio).dp, (-20*dimensionsRatio).dp).scale(4f*dimensionsRatio)
        )
        Image(
            imageVector = CloudVector,
            contentDescription = null,
            modifier = modifier.size((250*dimensionsRatio).dp, (100*dimensionsRatio).dp).offset((-150*dimensionsRatio).dp, (10*dimensionsRatio).dp).scale(scaleX = 4f*dimensionsRatio, scaleY = 3f*dimensionsRatio)
        )
    }
}
