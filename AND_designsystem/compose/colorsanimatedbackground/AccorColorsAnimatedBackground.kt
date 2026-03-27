package com.accor.designsystem.compose.colorsanimatedbackground

import android.os.Build
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import com.accor.designsystem.core.compose.utils.rememberAnimatable
import kotlinx.coroutines.launch
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

@Composable
fun AccorColorsAnimatedBackground(
    modifier: Modifier = Modifier,
) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return
    val rotationTransition = rememberInfiniteTransition(label = "RotationTransition")
    val rotation by rotationTransition.animateFloat(
        initialValue = 0F,
        targetValue = 360F,
        animationSpec = infiniteRepeatable(
            animation = tween(rotationDurationInMillis.toInt(), easing = LinearEasing),
        ),
        label = "Rotation",
    )
    val overlayColor = MaterialTheme.colors.surface

    BoxWithConstraints(
        modifier = modifier
            .blur(100.dp, BlurredEdgeTreatment.Unbounded)
            .drawWithContent {
                drawContent()
                drawRect(color = overlayColor, alpha = OVERLAY_ALPHA)
            }
            .graphicsLayer { rotationZ = rotation },
        contentAlignment = Alignment.Center,
    ) {
        Circle(
            modifier = Modifier.offset(
                x = 0.dp,
                y = -this.maxHeight.div(CIRCLE_OFFSET_Y_FRACTION),
            ),
            size = (this.maxWidth.takeIf { it > this.maxHeight } ?: this.maxHeight).div(2),
            color = circle1Color.copy(
                alpha = if (MaterialTheme.colors.isLight) CIRCLE_1_LIGHT_ALPHA else CIRCLE_1_DARK_ALPHA,
            ),
            delay = 0,
        )
        Circle(
            modifier = Modifier.offset(
                x = this.maxWidth.div(CIRCLE_OFFSET_X_FRACTION),
                y = this.maxHeight.div(CIRCLE_OFFSET_Y_FRACTION),
            ),
            size = (this.maxWidth.takeIf { it > this.maxHeight } ?: this.maxHeight).div(2),
            color = circle2Color.copy(
                alpha = if (MaterialTheme.colors.isLight) CIRCLE_2_LIGHT_ALPHA else CIRCLE_2_DARK_ALPHA,
            ),
            delay = 400,
        )
        Circle(
            modifier = Modifier.offset(
                x = -this.maxWidth.div(CIRCLE_OFFSET_X_FRACTION),
                y = this.maxHeight.div(CIRCLE_OFFSET_Y_FRACTION),
            ),
            size = (this.maxWidth.takeIf { it > this.maxHeight } ?: this.maxHeight).div(2),
            color = circle3Color.copy(
                alpha = if (MaterialTheme.colors.isLight) CIRCLE_3_LIGHT_ALPHA else CIRCLE_3_DARK_ALPHA,
            ),
            delay = 800,
        )
    }
}

@Suppress("MagicNumber")
@Composable
private fun Circle(
    modifier: Modifier = Modifier,
    size: Dp,
    color: Color,
    delay: Int,
) {
    val coroutineScope = rememberCoroutineScope()
    val scale by rememberAnimatable(initialValue = 1F) // de 1 à 1.2
    val transform by rememberAnimatable(initialValue = 0F) // de -0.2F à 0.2F
    var isAnimating by rememberSaveable { mutableStateOf(true) }

    DisposableEffect(Unit) {
        coroutineScope.launch {
            while (isAnimating) {
                scale.accorAnimateTo(
                    targetValue = Random.nextInt(100, 120).toFloat().div(100F),
                    animationSpec = tween(
                        durationMillis = 1000,
                        easing = LinearEasing,
                        delayMillis = delay + Random.nextInt(0, 600)
                    ),
                )
            }
        }
        coroutineScope.launch {
            while (isAnimating) {
                transform.accorAnimateTo(
                    targetValue = Random.nextInt(-20, 20).toFloat().div(100F),
                    animationSpec = tween(
                        durationMillis = 1600,
                        easing = LinearEasing,
                        delayMillis = delay + Random.nextInt(0, 600)
                    ),
                )
            }
        }
        onDispose {
            isAnimating = false
        }
    }

    Canvas(modifier = modifier.size(size)) {
        withTransform(
            transformBlock = {
                scale(scale.value)
                transform(
                    Matrix(
                        floatArrayOf(
                            1f, 0f, 0f, 0f,
                            transform.value, 1f, 0f, 0f,
                            0f, 0f, 1f, 0f,
                            0f, 0f, 0f, 1f,
                        )
                    )
                )
            }
        ) {
            drawCircle(color = color)
        }
    }
}

private const val OVERLAY_ALPHA = 0.5F
private const val CIRCLE_OFFSET_X_FRACTION = 3
private const val CIRCLE_OFFSET_Y_FRACTION = 5
private const val CIRCLE_1_DARK_ALPHA = 0.8F
private const val CIRCLE_2_DARK_ALPHA = 0.8F
private const val CIRCLE_3_DARK_ALPHA = 0.8F
private const val CIRCLE_1_LIGHT_ALPHA = 0.6F
private const val CIRCLE_2_LIGHT_ALPHA = 0.8F
private const val CIRCLE_3_LIGHT_ALPHA = 0.98F

// TODO remove when the colors are in DS
@Suppress("MagicNumber")
private val circle1Color = Color(0xFFDB00FF)

@Suppress("MagicNumber")
private val circle2Color = Color(0xFFFCFF5A)

@Suppress("MagicNumber")
private val circle3Color = Color(0xFF91C6CC)
private val rotationDurationInMillis = 30.seconds.inWholeMilliseconds

@Preview
@Composable
private fun Preview() {
    AccorTheme {
        AccorColorsAnimatedBackground(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
        )
    }
}
