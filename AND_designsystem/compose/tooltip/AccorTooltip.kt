package com.accor.designsystem.compose.tooltip

import androidx.compose.animation.core.AnimationConstants.DefaultDurationMillis
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.RichTooltip
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupPositionProvider
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.button.AccorButtonTextLink
import com.accor.designsystem.compose.iconbutton.AccorIconButton
import com.accor.designsystem.compose.modifier.visibility.onVisibleOnScreen
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.VibrationType
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.preview.ThemePreviews
import com.accor.designsystem.compose.utils.roundToPx
import com.accor.designsystem.compose.utils.vibrate
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.filter

@Composable
fun AccorTooltip(
    modifier: Modifier = Modifier,
    label: String,
    positioning: TooltipAnchorPosition,
    testTagComponent: String,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val state = rememberTooltipState()

    LaunchedEffect(state.isVisible) {
        if (state.isVisible) context.vibrate(VibrationType.Interaction)
    }

    TooltipBox(
        modifier = modifier,
        positionProvider = rememberTooltipPositionProvider(
            positioning = positioning,
            spacingBetweenTooltipAndAnchor = 16.dp,
        ),
        tooltip = {
            AccorTheme(isInDarkTheme = MaterialTheme.colors.isLight) {
                PlainTooltip(
                    containerColor = MaterialTheme.colors.surface,
                    contentColor = MaterialTheme.colors.onSurface,
                ) {
                    AccorText(
                        text = AccorTextValue.String(label),
                        style = AccorTextStyle.Custom(LocalTextStyle.current),
                        testTagComponent = testTagComponent,
                    )
                }
            }
        },
        state = state,
        content = content,
    )
}

@Composable
fun AccorRichTooltip(
    modifier: Modifier = Modifier,
    isVisible: Boolean,
    title: AccorTextValue?,
    message: AccorTextValue,
    action: AccorTooltipAction? = null,
    interactionSource: MutableInteractionSource? = null,
    positionProvider: PopupPositionProvider = rememberAccorRichTooltipPositionProvider(),
    testTagComponent: String,
    onTooltipVisibleOnce: () -> Unit = {},
    onDismiss: () -> Unit,
    content: @Composable () -> Unit,
) {
    val state = rememberTooltipState(isPersistent = true)
    var isTooltipBoxVisibleOnce by remember { mutableStateOf(false) }
    val press = PressInteraction.Press(Offset.Zero)
    val currentOnDismiss by rememberUpdatedState(onDismiss)

    LaunchedEffect(interactionSource) {
        snapshotFlow { state.isVisible }
            .drop(1) // Drop the default state
            .filter { !it }
            .collect {
                interactionSource?.tryEmit(PressInteraction.Cancel(press))
                currentOnDismiss()
            }
    }

    LaunchedEffect(isVisible, isTooltipBoxVisibleOnce) {
        if (isVisible && isTooltipBoxVisibleOnce) {
            delay(DefaultDurationMillis.toLong())
            interactionSource?.tryEmit(press)
            state.show()
        }
    }

    TooltipBox(
        modifier = modifier.onVisibleOnScreen(viewportBounds = null) {
            isTooltipBoxVisibleOnce = true
            onTooltipVisibleOnce()
        },
        positionProvider = positionProvider,
        enableUserInput = false,
        tooltip = {
            AccorTheme(isInDarkTheme = MaterialTheme.colors.isLight) {
                RichTooltip(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    title = title?.takeIf { it.isNotBlank() }?.let {
                        {
                            AccorText(
                                text = title,
                                style = AccorTextStyle.Custom(LocalTextStyle.current),
                                testTagComponent = "${testTagComponent}Title",
                            )
                        }
                    },
                    text = {
                        AccorText(
                            text = message,
                            style = AccorTextStyle.Custom(LocalTextStyle.current),
                            testTagComponent = "${testTagComponent}Message",
                        )
                    },
                    action = action?.let {
                        {
                            AccorButtonTextLink(
                                modifier = Modifier.offset(x = (-12).dp),
                                text = it.text,
                                testTagComponent = "${testTagComponent}Action",
                                onClick = it.onClick,
                            )
                        }
                    },
                    colors = TooltipDefaults.richTooltipColors(
                        containerColor = MaterialTheme.colors.surface,
                        contentColor = MaterialTheme.colors.onSurface,
                        titleContentColor = MaterialTheme.colors.onSurface,
                        actionContentColor = AccorColor.NewColors.Link,
                    ),
                )
            }
        },
        state = state,
        content = content,
    )
}

@Composable
fun rememberAccorRichTooltipPositionProvider(
    spacingVerticalBetweenTooltipAndAnchor: Dp = 4.dp,
    preferredVerticalPosition: AccorTooltipPreferredVerticalPosition = AccorTooltipPreferredVerticalPosition.BELOW,
): PopupPositionProvider {
    val tooltipAnchorSpacingVertical = spacingVerticalBetweenTooltipAndAnchor.roundToPx()

    return remember(tooltipAnchorSpacingVertical, preferredVerticalPosition) {
        object : PopupPositionProvider {
            override fun calculatePosition(
                anchorBounds: IntRect,
                windowSize: IntSize,
                layoutDirection: LayoutDirection,
                popupContentSize: IntSize,
            ): IntOffset {
                val x = anchorBounds.left + (anchorBounds.width - popupContentSize.width) / 2
                val y = when (preferredVerticalPosition) {
                    AccorTooltipPreferredVerticalPosition.ABOVE -> {
                        (anchorBounds.top - popupContentSize.height - tooltipAnchorSpacingVertical)
                            .takeIf { it >= 0 }
                            ?: (anchorBounds.bottom + tooltipAnchorSpacingVertical)
                    }

                    AccorTooltipPreferredVerticalPosition.BELOW -> {
                        (anchorBounds.bottom + tooltipAnchorSpacingVertical)
                            .takeIf { it + popupContentSize.height < windowSize.height }
                            ?: (anchorBounds.top - popupContentSize.height - tooltipAnchorSpacingVertical)
                    }
                }
                return IntOffset(x, y)
            }
        }
    }
}

enum class AccorTooltipPreferredVerticalPosition {

    ABOVE,
    BELOW,
}

data class AccorTooltipAction(
    val text: String,
    val onClick: () -> Unit,
)

@ThemePreviews
@Composable
private fun Preview() {
    AccorTheme {
        val interactionSource = remember { MutableInteractionSource() }
        var isVisible by remember { mutableStateOf(false) }

        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.TopCenter,
        ) {
            AccorRichTooltip(
                isVisible = isVisible,
                title = AccorTextValue.String("Title"),
                message = AccorTextValue.String(LoremIpsum(30).values.joinToString(" ")),
                action = AccorTooltipAction(text = "Action", onClick = { isVisible = false }),
                interactionSource = interactionSource,
                testTagComponent = "",
                onDismiss = { isVisible = false },
            ) {
                AccorIconButton(
                    iconImageVector = Icons.Outlined.Info,
                    iconContentDescription = null,
                    interactionSource = interactionSource,
                    testTagComponent = "",
                    onClick = { isVisible = true },
                )
            }
        }
    }
}
