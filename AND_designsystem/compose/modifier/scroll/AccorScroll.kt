@file:Suppress("LongParameterList")

package com.accor.designsystem.compose.modifier.scroll

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerHigh
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.utils.onlyIf

fun Modifier.accorVerticalScroll(
    scrollState: ScrollState,
    enabled: Boolean = true,
    flingBehavior: FlingBehavior? = null,
    reverseScrolling: Boolean = false,
    hasScrollBar: Boolean = false,
    shouldAlwaysShowScrollBar: Boolean = true,
) = verticalScroll(
    state = scrollState,
    enabled = enabled,
    flingBehavior = flingBehavior,
    reverseScrolling = reverseScrolling,
).onlyIf(hasScrollBar) {
    scrollbar(
        scrollState = scrollState,
        isHorizontal = false,
        alwaysShown = shouldAlwaysShowScrollBar,
    )
}

fun Modifier.accorHorizontalScroll(
    scrollState: ScrollState,
    enabled: Boolean = true,
    flingBehavior: FlingBehavior? = null,
    reverseScrolling: Boolean = false,
    hasScrollBar: Boolean = false,
    shouldAlwaysShowScrollBar: Boolean = true,
) = horizontalScroll(
    state = scrollState,
    enabled = enabled,
    flingBehavior = flingBehavior,
    reverseScrolling = reverseScrolling,
).onlyIf(hasScrollBar) {
    scrollbar(
        scrollState = scrollState,
        isHorizontal = true,
        alwaysShown = shouldAlwaysShowScrollBar,
    )
}

private fun Modifier.scrollbar(
    scrollState: ScrollState,
    isHorizontal: Boolean,
    alwaysShown: Boolean,
): Modifier = composed {
    val knobColor = AccorColor.getColor(light = SurfaceContainerHigh, dark = SurfaceContainerMid)

    drawWithContent {
        drawContent()

        if (alwaysShown || scrollState.isScrollInProgress) {
            val knobSize: Float = 100.dp.toPx()
            val knobCornerRadius: Float = 4.dp.toPx()
            val thickness: Float = 4.dp.toPx()
            val knobPosition = scrollState.value.toFloat()
                .times(((if (isHorizontal) size.width else size.height) - knobSize) / scrollState.maxValue)

            drawRoundRect(
                color = knobColor,
                topLeft = when {
                    isHorizontal -> Offset(knobPosition, size.height - thickness)
                    else -> Offset(size.width - thickness, knobPosition)
                },
                size = if (isHorizontal) Size(knobSize, thickness) else Size(thickness, knobSize),
                cornerRadius = CornerRadius(x = knobCornerRadius, y = knobCornerRadius),
            )
        }
    }
}
