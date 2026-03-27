package com.accor.designsystem.swipeablecardstack

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.calculateTargetValue
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.splineBasedDecay
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitHorizontalTouchSlopOrCancellation
import androidx.compose.foundation.gestures.horizontalDrag
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.IntOffset
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.lang.Float.min
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

@Suppress("LongParameterList", "LongMethod", "MagicNumber")
fun Modifier.swipeableToBack(
    swipingTutorialEnabled: Boolean,
    onSwipe: () -> Unit = {},
    onSwipeTutorialDone: () -> Unit = {},
    onClick: () -> Unit = {},
    onDrag: (draggingCompletion: Float) -> Unit = {},
    flingToBackAnimationDuration: Int = 600,
    maxDistanceToFlingRatio: Float = 3f,
    overshootDistance: Float = 40f,
    overshootResetDuration: Int = 70,
): Modifier = composed {
    var hasHadUserInteraction by remember { mutableStateOf(false) }
    var tutorialHasBeenTriggered by rememberSaveable { mutableStateOf(false) }
    val windowWidth = LocalConfiguration.current.screenWidthDp
    val offsetX = remember { Animatable(0f) }
    var draggingToLeft by remember { mutableStateOf(true) }
    val easeInOutEasing = CubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f)
    val coroutineScope = rememberCoroutineScope()
    // when translation occur, we calculate the ratio between no drag and max drag to trigger the onDrag callback
    LaunchedEffect(offsetX.value) {
        onDrag(
            min(
                ((if (hasHadUserInteraction) offsetX.targetValue else offsetX.value) / windowWidth).absoluteValue,
                1f,
            )
        )
    }
    LaunchedEffect(Unit) {
        delay(2000)
        if (swipingTutorialEnabled && hasHadUserInteraction.not() && tutorialHasBeenTriggered.not()) {
            tutorialHasBeenTriggered = true
            offsetX.accorAnimateTo(
                targetValue = 0f,
                initialVelocity = 0f,
                animationSpec = keyframes {
                    durationMillis = 1500
                    -200f at 1200 using FastOutSlowInEasing
                    -200f at 1500
                    40f at 1400 using FastOutLinearInEasing
                    0f at 1500 using LinearOutSlowInEasing
                },
            )
            onSwipeTutorialDone()
        }
    }

    clickable {
        // Reset offsetX if click during tutorial
        coroutineScope.launch {
            offsetX.snapTo(0f)
        }
        onClick()
    }
        // listen to point input
        .pointerInput(Unit) {
            val decay = splineBasedDecay<Float>(this)
            coroutineScope {
                while (isActive) {
                    // cf: https://developer.android.com/codelabs/jetpack-compose-animation?hl=fr#7
                    // Interrupt any ongoing animation.
                    offsetX.stop()
                    // Prepare for drag events and record velocity of a fling.
                    val velocityTracker = VelocityTracker()
                    // Wait for drag events.
                    awaitPointerEventScope {
                        val pointerId = awaitFirstDown().id
                        // https://accor-it.atlassian.net/browse/DAPP-32456
                        // Prevents a "freeze" in gesture detection if pointer event occurs while animating
                        if (offsetX.isRunning) {
                            launch {
                                offsetX.stop()
                            }
                        }
                        // Await for confirmation this is not a touch slop (happens when user click or scroll vertically)
                        // When we have the confirmation that this is not a touch slop, we consume the change so other
                        // listener does not interrupt the dragging motion (such as the click or scrolling motion)
                        awaitHorizontalTouchSlopOrCancellation(pointerId) { change, _ ->
                            change.consume()
                        }
                        // Listen for horizontal dragging motion
                        horizontalDrag(pointerId) { change ->
                            hasHadUserInteraction = true
                            // Detect if dragging to left or right
                            draggingToLeft = change.positionChange().x <= 0
                            // Record the position after offset
                            val horizontalDragOffset = offsetX.value + change.positionChange().x
                            launch {
                                // Overwrite the `Animatable` value while the element is dragged.
                                offsetX.snapTo(horizontalDragOffset)
                            }
                            // Record the velocity of the drag.
                            velocityTracker.addPosition(change.uptimeMillis, change.position)
                            // We don't consume the gesture event so other modifier and composable can react to gesture
                        }
                    }
                    // Pointer event has been consumed, we now use the resulting velocity and the current offset to
                    // calculate the target offset and establish if we should fling the card to the back or reset it
                    val velocity = velocityTracker.calculateVelocity().x
                    val targetOffsetX = decay.calculateTargetValue(offsetX.value, velocity)

                    if (targetOffsetX.absoluteValue <= size.width * 0.80) {
                        // Not enough velocity; Reset.
                        launch {
                            offsetX.accorAnimateTo(
                                targetValue = 0f, initialVelocity = velocity, animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                    stiffness = Spring.StiffnessMediumLow,
                                )
                            )
                        }
                    } else {
                        // Enough velocity to fling the card to the back
                        val maxDistanceToFling = (size.width * maxDistanceToFlingRatio)
                        val absoluteDistanceToFling = min(
                            targetOffsetX.absoluteValue + (size.width / 2), maxDistanceToFling
                        )
                        val distanceToFling = if (draggingToLeft) -absoluteDistanceToFling else absoluteDistanceToFling

                        launch {
                            offsetX.accorAnimateTo(
                                targetValue = 0f,
                                initialVelocity = velocity,
                                animationSpec = keyframes {
                                    durationMillis = flingToBackAnimationDuration
                                    distanceToFling at (flingToBackAnimationDuration / 2) with easeInOutEasing
                                    (if (draggingToLeft) overshootDistance else -overshootDistance) at
                                        flingToBackAnimationDuration - overshootResetDuration
                                },
                            )
                        }
                        onSwipe()
                    }
                }
            }
        }
        .offset { IntOffset(offsetX.value.roundToInt(), 0) }
        .graphicsLayer {
            transformOrigin = TransformOrigin.Center
        }
}
