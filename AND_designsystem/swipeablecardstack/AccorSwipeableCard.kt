package com.accor.designsystem.swipeablecardstack

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.accor.designsystem.compose.card.AccorCard
import com.accor.designsystem.compose.card.AccorCardDefaults
import com.accor.designsystem.compose.utils.lighten
import kotlin.math.pow

@Suppress("MagicNumber", "LongMethod")
@Composable
internal fun AccorSwipeableCard(
    modifier: Modifier = Modifier,
    order: () -> Int,
    totalCount: Int,
    draggingCompletion: () -> Float,
    cardContent: @Composable (() -> Unit),
    cardBackground: Color,
    cardShape: Shape = RoundedCornerShape(12.dp),
    exitScaleDownRatio: Float = 0.1f,
    hiddenScaleXRatio: Float = 0.04f,
    hiddenScaleYRation: Float = -0.1f,
    cardElevationIncrease: Dp = 3.dp,
    orderTransitionAnimationSpec: AnimationSpec<Float> = tween(100, easing = LinearEasing),
    onFrontDisplay: () -> Unit = {},
) {
    // Using a lambda to prevent recomposition
    val draggingCompletionValue = draggingCompletion()
    val orderValue = order()
    val currentOnFrontDisplay by rememberUpdatedState(newValue = onFrontDisplay)
    val animatedXScale by animateFloatAsState(
        targetValue = when (orderValue) {
            0 -> 1 - exitScaleDownRatio * draggingCompletionValue
            else -> 1f + orderValue * hiddenScaleXRatio - hiddenScaleXRatio * draggingCompletionValue
        },
        animationSpec = orderTransitionAnimationSpec,
    )
    val animatedYScale by animateFloatAsState(
        targetValue = when (orderValue) {
            0 -> 1f - exitScaleDownRatio * draggingCompletionValue
            else -> 1f + orderValue * hiddenScaleYRation - hiddenScaleYRation * draggingCompletionValue
        },
        animationSpec = orderTransitionAnimationSpec,
    )
    val visibility by animateFloatAsState(
        targetValue = when (orderValue) {
            0 -> 1f
            1 -> draggingCompletionValue
            else -> 0f
        },
        animationSpec = orderTransitionAnimationSpec,
    )
    val animateZIndex by animateFloatAsState(
        targetValue = (totalCount - orderValue + 1 * draggingCompletionValue),
    )

    LaunchedEffect(orderValue) {
        if (orderValue == 0) currentOnFrontDisplay()
    }

    AccorCard(
        modifier = modifier
            .zIndex(animateZIndex)
            .scale(scaleX = animatedXScale, scaleY = animatedYScale),
        // In dark mode, we want each card to be more and more light
        colors = AccorCardDefaults.elevatedCardColors(
            containerColor = if (isSystemInDarkTheme() && orderValue > 0) {
                // Sum of the n first terms of the following geometric series: a_n = 0.2 * (0.5)^(n-1)
                // Result will be: 0.2, 0.3, 0.35, 0.3750... Step is reduced by half each time
                cardBackground.lighten(0.2f * (1 - 0.5f.pow(orderValue)) / (1f - 0.5f))
            } else {
                cardBackground
            },
        ),
        shape = cardShape,
        elevation = cardElevationIncrease * (totalCount - orderValue),
        testTagComponent = "swipeable",
    ) {
        Box(modifier = Modifier.alpha(visibility)) {
            cardContent()
        }
    }
}
