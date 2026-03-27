@file:Suppress("LongParameterList", "LongMethod")

package com.accor.designsystem.compose.button

import android.content.Context.ACCESSIBILITY_SERVICE
import android.view.accessibility.AccessibilityManager
import androidx.compose.animation.core.EaseOutBounce
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.ContentAlpha
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.MaterialTheme
import androidx.compose.material.SwipeableState
import androidx.compose.material.rememberSwipeableState
import androidx.compose.material.swipeable
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection.Rtl
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.accor.designsystem.compose.AccorColor.NewColors.OnPrimary
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorColor.NewColors.Surface
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.button.AccorSlidingButtonState.DEFAULT
import com.accor.designsystem.compose.button.AccorSlidingButtonState.SLIDED
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.modifier.clickable.accorClickable
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.surface.AccorSurface
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor.Custom
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.LocalAccorFontScale
import com.accor.designsystem.compose.utils.accorFillMaxHeight
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.ChevronRightDouble
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

@Composable
fun AccorSlidingButton(
    modifier: Modifier = Modifier,
    text: String,
    accessibilityText: String,
    isEnabled: Boolean = true,
    isLoading: Boolean = false,
    testTagComponent: String,
    onSlided: () -> Unit,
) {
    val accessibilityManager = LocalContext.current.getSystemService(ACCESSIBILITY_SERVICE) as? AccessibilityManager

    if (accessibilityManager?.isTouchExplorationEnabled == true) {
        AccorButtonPrimary(
            modifier = modifier.accorFillMaxWidth(),
            text = accessibilityText,
            testTagComponent = testTagComponent,
            onClick = onSlided,
        )
    } else {
        val swipeableState = rememberSwipeableState(DEFAULT)
        val backgroundColor = Primary
        val contentColor = OnPrimary
        val disabledBackgroundColor = MaterialTheme.colors.surface
        val disabledContentColor = MaterialTheme.colors.onSurface

        LaunchedEffect(!swipeableState.isAnimationRunning && swipeableState.currentValue == SLIDED) {
            if (!swipeableState.isAnimationRunning && swipeableState.currentValue == SLIDED) onSlided()
        }

        LaunchedEffect(isLoading) {
            if (isLoading) swipeableState.snapTo(DEFAULT)
        }

        AccorSurface(
            modifier = modifier
                .accorFillMaxWidth()
                .accorTestTag(type = AccorTestTag.Type.SlidingButton, component = testTagComponent),
            shape = AccorShapes.button,
            containerColor = if (isEnabled) backgroundColor
            else disabledContentColor.copy(alpha = 0.12f).compositeOver(disabledBackgroundColor),
            contentColor = if (isEnabled) contentColor else disabledContentColor.copy(alpha = ContentAlpha.disabled),
        ) {
            BoxWithConstraints(
                modifier = Modifier.defaultMinSize(minWidth = 88.dp, minHeight = ButtonDefaults.MinHeight),
                contentAlignment = Alignment.Center,
            ) {
                Content(
                    modifier = Modifier.graphicsLayer { this.alpha = if (isLoading) 0F else 1F },
                    swipeableState = swipeableState,
                    text = text,
                    isEnabled = isEnabled,
                    disabledBackgroundColor = disabledContentColor
                        .copy(alpha = 0.28f)
                        .compositeOver(disabledBackgroundColor),
                    testTagComponent = testTagComponent,
                )
                CircularProgressIndicator(
                    modifier = Modifier
                        .graphicsLayer { this.alpha = if (isLoading) 1F else 0F }
                        .size(ButtonDefaults.IconSize)
                        .padding(2.dp),
                    color = LocalContentColor.current,
                    strokeWidth = 1.dp,
                )
            }
        }
    }
}

@Composable
private fun BoxWithConstraintsScope.Content(
    modifier: Modifier = Modifier,
    swipeableState: SwipeableState<AccorSlidingButtonState>,
    text: String,
    isEnabled: Boolean,
    disabledBackgroundColor: Color,
    testTagComponent: String,
) {
    val density = LocalDensity.current
    val coroutineScope = rememberCoroutineScope()
    val slidingButtonTranslationX by remember { derivedStateOf { swipeableState.offset.value } }
    var bounceFraction by remember { mutableFloatStateOf(-1F) }
    val widthInPx = LocalDensity.current.run { maxWidth.toPx() }
    val iconWidth = if (LocalAccorFontScale.current.isLarge) 64.dp else 56.dp
    SideEffect { slidingButtonTranslationX } // To avoid a glitch, ensure the value is used. Yes, this is tragic
    Row(
        modifier = modifier
            .accorClickable(
                enabled = isEnabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) {
                if (
                    bounceFraction == -1F &&
                    !swipeableState.isAnimationRunning &&
                    swipeableState.currentValue == DEFAULT
                ) {
                    coroutineScope.launch {
                        bounceFraction = 0F
                        animate(
                            initialValue = 0F,
                            targetValue = 0.15F,
                            animationSpec = tween(easing = FastOutSlowInEasing),
                        ) { value, _ -> bounceFraction = value }
                        animate(
                            initialValue = 0.15F,
                            targetValue = 0F,
                            animationSpec = tween(easing = EaseOutBounce),
                        ) { value, _ -> bounceFraction = value }
                        bounceFraction = -1F
                    }
                }
            }
            .height(IntrinsicSize.Max)
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        SlidingButton(
            modifier = Modifier
                .accorFillMaxHeight()
                .zIndex(1F),
            swipeableState = swipeableState,
            widthInPx = widthInPx,
            iconWidth = iconWidth,
            isEnabled = isEnabled,
            backgroundColor = Surface,
            disabledBackgroundColor = disabledBackgroundColor,
            translationX = { if (bounceFraction >= 0F) widthInPx.times(bounceFraction) else slidingButtonTranslationX },
        )
        Text(
            modifier = Modifier.weight(1F),
            text = text,
            translationX = { slidingButtonTranslationX.div(TEXT_TRANSLATION_X_RATIO) },
            alpha = { 1F - (slidingButtonTranslationX / (widthInPx - density.run { (iconWidth + 8.dp).toPx() })) },
            testTagComponent = testTagComponent,
        )
    }
}

@Composable
private fun Text(
    modifier: Modifier = Modifier,
    text: String,
    translationX: () -> Float,
    alpha: () -> Float,
    testTagComponent: String,
) {
    val layoutDirection = LocalLayoutDirection.current

    AccorText(
        modifier = modifier
            .padding(end = 8.dp)
            .graphicsLayer {
                this.translationX = if (layoutDirection == Rtl) -translationX() else translationX()
                this.alpha = alpha()
            },
        text = AccorTextValue.String(
            value = text,
            textAlign = TextAlign.Center,
        ),
        style = AccorTextStyle.Cta(color = Custom(LocalContentColor.current)),
        testTagComponent = testTagComponent,
    )
}

@Composable
private fun SlidingButton(
    modifier: Modifier = Modifier,
    swipeableState: SwipeableState<AccorSlidingButtonState>,
    widthInPx: Float,
    iconWidth: Dp,
    isEnabled: Boolean,
    backgroundColor: Color,
    disabledBackgroundColor: Color,
    translationX: () -> Float,
) {
    val layoutDirection = LocalLayoutDirection.current
    val density = LocalDensity.current

    Box(
        modifier = modifier
            .graphicsLayer {
                this.scaleX = if (layoutDirection == Rtl) -1F else 1F
                this.translationX = if (layoutDirection == Rtl) -translationX() else translationX()
            }
            .swipeable(
                enabled = isEnabled,
                state = swipeableState,
                anchors = mapOf(0F to DEFAULT, widthInPx - density.run { (iconWidth + 8.dp).toPx() } to SLIDED),
                thresholds = { _, _ -> FractionalThreshold(fraction = 1F) },
                velocityThreshold = SlidingButtonVelocityThreshold,
                orientation = Orientation.Horizontal,
            )
            .background(
                color = if (isEnabled) backgroundColor else disabledBackgroundColor,
                shape = AccorShapes.button,
            ),
        contentAlignment = Alignment.Center,
    ) {
        AccorIcon(
            modifier = Modifier
                .width(iconWidth)
                .padding(vertical = 4.dp, horizontal = 4.dp),
            imageVector = AccorIcons.ChevronRightDouble,
            tint = Primary.copy(alpha = if (isEnabled) 1F else DISABLED_ICON_ALPHA),
            contentDescription = null,
            testTagComponent = "slidingButtonSwipeIcon",
        )
    }
}

private enum class AccorSlidingButtonState {

    DEFAULT,
    SLIDED,
}

// Huge velocity threshold to disable fling
private val SlidingButtonVelocityThreshold: Dp = 100000.dp
private const val TEXT_TRANSLATION_X_RATIO: Int = 2
private const val DISABLED_ICON_ALPHA: Float = 0.3F

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        var isLoading by remember { mutableStateOf(false) }

        LaunchedEffect(isLoading) {
            if (isLoading) {
                delay(2.seconds)
                isLoading = false
            }
        }

        Column(
            modifier = Modifier
                .width(350.dp)
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorSlidingButton(
                text = "Glisser pour activer l'offre",
                accessibilityText = "Activer l'offre",
                isEnabled = true,
                isLoading = isLoading,
                onSlided = { isLoading = true },
                testTagComponent = "",
            )
            AccorSlidingButton(
                text = "Glisser pour activer l'offre",
                accessibilityText = "Activer l'offre",
                isEnabled = true,
                isLoading = true,
                onSlided = {},
                testTagComponent = "",
            )
            AccorSlidingButton(
                text = "Glisser pour activer l'offre",
                accessibilityText = "Activer l'offre",
                isEnabled = false,
                isLoading = isLoading,
                onSlided = { isLoading = true },
                testTagComponent = "",
            )
            AccorSlidingButton(
                text = "Glisser pour activer l'offre",
                accessibilityText = "Activer l'offre",
                isEnabled = false,
                isLoading = true,
                onSlided = {},
                testTagComponent = "",
            )
        }
    }
}
