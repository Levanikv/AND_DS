package com.accor.designsystem.swipeablecardstack

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.utils.onlyIf
import kotlinx.collections.immutable.ImmutableList
import java.util.Collections

@Suppress("MagicNumber", "LongMethod")
@Composable
fun AccorSwipeableCardStack(
    modifier: Modifier = Modifier,
    cardContents: ImmutableList<AccorSwipeableCardContent>,
    contentDescription: String,
    swipingTutorialEnabled: Boolean,
    cardBackground: Color = AccorColor.NewColors.SurfaceContainerMid,
    cardShape: Shape = RoundedCornerShape(12.dp),
    exitAnimationScaleDownRatio: Float = 0.1f,
    hiddenScaleXRatio: Float = 0.03f,
    hiddenScaleYRation: Float = -0.1f,
    cardElevationIncrease: Dp = 3.dp,
    orderTransitionAnimationSpec: AnimationSpec<Float> = tween(100, easing = LinearEasing),
    flingToBackAnimationDuration: Int = 600,
    maxDistanceToFlingRatio: Float = 3f,
    overshootDistance: Float = 40f,
    overshootResetDuration: Int = 70,
    onImpressionHit: ((String) -> Unit)? = null,
    onSwipeTutorialDone: () -> Unit = {},
) {
    var order by remember { mutableStateOf(List(cardContents.size) { index -> index }) }
    LaunchedEffect(cardContents.size) {
        order = List(cardContents.size) { index -> index }
    }
    var cardDraggingCompletion by remember { mutableStateOf(0f) }

    Box(
        // TODO improve this system by actually measuring the width and calculating the total width by using the
        // ((hiddenScaleXRatio * itemWidth * (order.size - 1) - itemWidth).toInt()).dp
        modifier = modifier.padding(horizontal = ((cardContents.size - 1) * 5).dp),
        contentAlignment = Alignment.Center,
    ) {
        cardContents.forEachIndexed { idx, cardContent ->
            AccorSwipeableCard(
                modifier = Modifier
                    .onlyIf(order.getOrNull(idx) == 0) {
                        semantics {
                            this.contentDescription = contentDescription
                            this.role = Role.Button
                            this.onClick {
                                cardContent.onClick()
                                true
                            }
                        }
                    }
                    .onlyIf(cardContents.size == 1) {
                        clickable {
                            cardContent.onClick()
                        }
                    }
                    .onlyIf(cardContents.size > 1) {
                        swipeableToBack(
                            swipingTutorialEnabled = swipingTutorialEnabled && order.getOrNull(idx) == 0,
                            flingToBackAnimationDuration = flingToBackAnimationDuration,
                            maxDistanceToFlingRatio = maxDistanceToFlingRatio,
                            overshootDistance = overshootDistance,
                            overshootResetDuration = overshootResetDuration,
                            onSwipe = {
                                val newOrder = order.toMutableList()
                                Collections.rotate(newOrder, 1)
                                order = newOrder.toList()
                            },
                            onClick = { cardContent.onClick() },
                            onDrag = {
                                cardDraggingCompletion = it
                            },
                            onSwipeTutorialDone = onSwipeTutorialDone,
                        )
                    },
                order = { order.getOrNull(idx) ?: 0 },
                draggingCompletion = { cardDraggingCompletion },
                totalCount = cardContents.size,
                cardContent = cardContent.content,
                cardBackground = cardBackground,
                cardShape = cardShape,
                exitScaleDownRatio = exitAnimationScaleDownRatio,
                hiddenScaleXRatio = hiddenScaleXRatio,
                hiddenScaleYRation = hiddenScaleYRation,
                cardElevationIncrease = cardElevationIncrease,
                orderTransitionAnimationSpec = orderTransitionAnimationSpec,
                onFrontDisplay = {
                    cardContent.impressionHit?.let { impressionHit ->
                        onImpressionHit?.invoke(impressionHit)
                    }
                },
            )
        }
    }
}
