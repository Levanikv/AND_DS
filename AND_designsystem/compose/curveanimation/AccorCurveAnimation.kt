@file:Suppress("MagicNumber")

package com.accor.designsystem.compose.curveanimation

import androidx.compose.animation.core.EaseOutBack
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.graphics.shapes.CornerRounding
import androidx.graphics.shapes.Morph
import androidx.graphics.shapes.RoundedPolygon
import androidx.graphics.shapes.rectangle
import androidx.graphics.shapes.toPath
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.utils.isInPreviewMode
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import com.accor.designsystem.core.compose.utils.rememberAnimatable
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

@Composable
fun AccorCurveAnimation(
    modifier: Modifier = Modifier,
    startAnimation: Boolean,
    borderColor: Color = Color(0xFF3D4892),
    backgroundBrush: Brush = AccorColor.NewColors.ClassicGradient,
) {
    if (!startAnimation) return
    val coroutineScope = rememberCoroutineScope()
    val morphProgress by rememberAnimatable(initialValue = if (isInPreviewMode()) 1F else 0F)
    val alphaProgress by rememberAnimatable(initialValue = if (isInPreviewMode()) 1F else 0F)
    val firstProgress by rememberAnimatable(initialValue = if (isInPreviewMode()) 1F else 0F)
    LaunchedEffect(Unit) {
        delay(DELAY_TO_START_CURVE_ANIMATION)
        coroutineScope.launch {
            morphProgress.accorAnimateTo(
                targetValue = 1F,
                animationSpec = tween(
                    durationMillis = 900,
                    easing = EaseOutBack,
                ),
            )
        }
        coroutineScope.launch {
            firstProgress.accorAnimateTo(
                targetValue = 1F,
                animationSpec = tween(
                    durationMillis = 1200,
                    delayMillis = 400,
                    easing = LinearOutSlowInEasing,
                ),
            )
        }
        coroutineScope.launch {
            alphaProgress.accorAnimateTo(
                targetValue = 1F,
                animationSpec = tween(
                    durationMillis = 2500,
                    delayMillis = 1600,
                    easing = LinearOutSlowInEasing,
                ),
            )
        }
    }
    Canvas(
        modifier = modifier
            .graphicsLayer {
                scaleX = 1.2F
                transformOrigin = TransformOrigin.Center.copy(pivotFractionX = 0F)
            },
    ) {
        val line = RoundedPolygon.rectangle(
            centerX = (size.width / 2F),
            centerY = size.height,
            width = size.width,
            height = 1F,
        )
        val vertices = run {
            floatArrayOf(
                size.width,
                size.height,
                0F,
                size.height,
                0F,
                size.height * (0.7F * firstProgress.value),
                size.width * 0.15F,
                size.height * (0.42F * firstProgress.value),
                size.width * 0.3F,
                size.height * (0.5F * firstProgress.value),
                size.width * 0.6F,
                0F,
                size.width * 0.8F,
                size.height * (0.4F * firstProgress.value),
                size.width,
                size.height * (0.3F * firstProgress.value),
            )
        }
        val rounding = run {
            val roundingNormal = 90f
            val roundingInner = 130f
            val roundingNone = 0f
            listOf(
                CornerRounding(roundingNone),
                CornerRounding(roundingNone),
                CornerRounding(roundingNone),
                CornerRounding(roundingNormal),
                CornerRounding(roundingNormal),
                CornerRounding(roundingNormal),
                CornerRounding(roundingInner),
                CornerRounding(roundingNone),
            )
        }
        val square = RoundedPolygon(
            vertices = vertices,
            perVertexRounding = rounding,
        )
        val morph = Morph(start = line, end = square)
        val morphPath = morph
            .toPath(progress = morphProgress.value)
            .asComposePath()
        translate(
            left = -75F,
            top = 6F,
        ) {
            drawPath(
                path = morphPath,
                color = borderColor,
                style = Stroke(width = 10F),
            )
            drawPath(
                path = morphPath,
                brush = backgroundBrush,
                alpha = alphaProgress.value,
                style = Fill,
            )
        }
    }
}

val DELAY_TO_START_CURVE_ANIMATION = 0.5.seconds
