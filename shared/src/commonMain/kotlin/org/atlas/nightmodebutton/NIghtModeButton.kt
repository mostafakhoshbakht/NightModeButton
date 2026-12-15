package org.atlas.nightmodebutton

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import org.atlas.nightmodebutton.drawings.Clouds
import org.atlas.nightmodebutton.drawings.Stars

@Preview
@Composable
fun NightModeButton(height: Dp = 100.dp, isNight: Boolean = false) {
    val density = LocalDensity.current
    val height = height
    val width = (height.value * 2.5).dp
    val sunAndMoonPadding = height / 10
    val sunDiameter = height - 2 * sunAndMoonPadding
    val sunColor = Color(red = 255, green = 185, blue = 18)
    val moonColor = Color(red = 195, green = 199, blue = 212)
    val moonPatchesColor = Color(red = 143, green = 151, blue = 164)
    val aureoleColor = Color.White.copy(alpha = 0.1f)
    val aureoleDistance = (width.value - height.value / 2) / 6
    val firstAureoleRadius = (2 * aureoleDistance).dp
    val secondAureoleRadius = (3 * aureoleDistance).dp
    val thirdAureoleRadius = (4 * aureoleDistance).dp

    val dayBackground = Color(red = 33, green = 110, blue = 183)
    val nightBackground = Color(red = 21, green = 29, blue = 43)
    val dayOffset = 0.dp
    val nightOffset = width - height


    var isNight by rememberSaveable { mutableStateOf(false) }
    val transition = updateTransition(isNight, label = "transition")
    val sunOffset by transition.animateDp(
        transitionSpec = { tween(durationMillis = 1000) },
        label = "sunOffset"
    ) { isNight ->
        when (isNight) {
            true -> nightOffset
            false -> dayOffset
        }
    }
    val backgroundColor by transition.animateColor(
        transitionSpec = { tween(durationMillis = 1000) },
        label = "backgroundColor"
    ) { isNight ->
        when (isNight) {
            true -> nightBackground
            false -> dayBackground
        }
    }
    val moonOffset by transition.animateDp(
        transitionSpec = { tween(durationMillis = 1000) },
        label = "moonOffset"
    ) { isNight ->
        when (isNight) {
            true -> 0.dp
            false -> sunDiameter
        }
    }
    val starsOffset by transition.animateDp(
        transitionSpec = { tween(durationMillis = 1000) },
        label = "starsOffset"
    ) { isNight ->
        when (isNight) {
            true -> 0.dp
            false -> -height
        }
    }
    val cloudsOffset by transition.animateDp(
        transitionSpec = { tween(durationMillis = 1000) },
        label = "cloudsOffset"
    ) { isNight ->
        when (isNight) {
            true -> height
            false -> 0.dp
        }
    }


    Box(
        Modifier
            .height(height)
            .aspectRatio(width / height)
            .clip(RoundedCornerShape(height / 2))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = { isNight = !isNight }
            )
    ) {

        //background sky
        Box(Modifier.fillMaxSize().background(backgroundColor))
        Box(Modifier.fillMaxSize().offset(y = starsOffset)) {
            Stars()
        }
        Box(Modifier.fillMaxSize().offset(y = cloudsOffset)) {
            Clouds(modifier = Modifier.fillMaxSize(), buttonHeight = height)
        }
        //the sun and the moon

        Box(
            Modifier.offset(sunOffset)
                .drawBehind {
                    drawCircle(
                        color = aureoleColor,
                        radius = firstAureoleRadius.toPx()
                    )
                }.drawBehind {
                    drawCircle(
                        color = aureoleColor,
                        radius = secondAureoleRadius.toPx()
                    )
                }.drawBehind {
                    drawCircle(
                        color = aureoleColor,
                        radius = thirdAureoleRadius.toPx()
                    )
                }) {
            Box(
                Modifier.padding(sunAndMoonPadding).fillMaxHeight().aspectRatio(1f)
                    .dropShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 6.dp,
                            color = Color.Black.copy(alpha = 0.3f),
                            spread = 3.dp,
                            offset = DpOffset(0.dp, 3.dp),
                        )
                    )
                    .clip(CircleShape).background(sunColor).innerShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 3.dp,
                            color = Color.Black.copy(alpha = 0.2f),
                            spread = 3.dp,
                            offset = DpOffset(-3.dp, -3.dp),
                        )
                    ).innerShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 3.dp,
                            color = Color.White.copy(alpha = 0.2f),
                            spread = 3.dp,
                            offset = DpOffset(3.dp, 3.dp),
                        )
                    )
            ) {
                Box(
                    Modifier.fillMaxSize().offset(x = moonOffset).dropShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 6.dp,
                            color = Color.Black.copy(alpha = 0.1f),
                            spread = 3.dp,
                            offset = DpOffset(0.dp, 3.dp),
                        )
                    ).clip(CircleShape).background(moonColor).innerShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 3.dp,
                            color = Color.Black.copy(alpha = 0.2f),
                            spread = 3.dp,
                            offset = DpOffset(-3.dp, -3.dp),
                        )
                    ).innerShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 3.dp,
                            color = Color.White.copy(alpha = 0.2f),
                            spread = 3.dp,
                            offset = DpOffset(3.dp, 3.dp),
                        )
                    )
                ) {
                    Box(
                        Modifier.fillMaxWidth(0.34f).fillMaxHeight(0.3f).offset(12.dp, 34.dp)
                            .drawBehind {
                                drawOval(color = moonPatchesColor)
                            })
                    Box(
                        Modifier.fillMaxWidth(0.2f).fillMaxHeight(0.2f).offset(32.dp, 14.dp)
                            .drawBehind {
                                drawOval(color = moonPatchesColor)
                            })
                    Box(
                        Modifier.fillMaxWidth(0.2f).fillMaxHeight(0.2f).offset(46.dp, 47.dp)
                            .drawBehind {
                                drawOval(color = moonPatchesColor)
                            })
                }
            }
        }
    }
}