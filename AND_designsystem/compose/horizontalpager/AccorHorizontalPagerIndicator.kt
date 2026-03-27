@file:Suppress("LongMethod")

package com.accor.designsystem.compose.horizontalpager

import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorShapes.linearProgressIndicator
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.lazyrow.AccorLazyRow
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.flipHorizontallyIfRtl
import com.accor.designsystem.compose.utils.getStart
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import com.accor.designsystem.core.compose.utils.rememberAnimatable
import kotlin.math.absoluteValue

@Composable
fun AccorHorizontalPagerIndicator(
    modifier: Modifier = Modifier,
    pagerState: PagerState,
    maxVisibleIndicator: Int = 5,
    mode: AccorHorizontalPagerIndicatorMode = AccorHorizontalPagerIndicatorMode.LARGE_ANIMATED,
    colors: AccorHorizontalPagerIndicatorColors = AccorHorizontalPagerIndicatorColors.Focus,
) {
    when (mode) {
        AccorHorizontalPagerIndicatorMode.LARGE_ANIMATED -> AnimatedPagerIndicator(
            modifier = modifier,
            mode = mode,
            pageCount = pagerState.pageCount,
            fractionProvider = pagerState::getOffsetDistanceInPages,
            colors = colors,
        )

        AccorHorizontalPagerIndicatorMode.STEPPER -> StepperIndicator(
            modifier = modifier,
            currentPage = pagerState.currentPage,
            pageCount = pagerState.pageCount,
            colors = colors,
        )

        else -> PagerIndicator(
            modifier = modifier,
            mode = mode,
            pageCount = pagerState.pageCount,
            maxVisibleIndicator = maxVisibleIndicator,
            currentPageProvider = { pagerState.currentPage },
            colors = colors,
        )
    }
}

@Composable
fun AccorHorizontalPagerIndicator(
    modifier: Modifier = Modifier,
    currentPage: Int,
    pageCount: Int,
    maxVisibleIndicator: Int = 5,
    mode: AccorHorizontalPagerIndicatorMode = AccorHorizontalPagerIndicatorMode.STEPPER,
    colors: AccorHorizontalPagerIndicatorColors = AccorHorizontalPagerIndicatorColors.Focus,
) {
    when (mode) {
        AccorHorizontalPagerIndicatorMode.STEPPER -> StepperIndicator(
            modifier = modifier,
            currentPage = currentPage,
            pageCount = pageCount,
            colors = colors,
        )

        else -> PagerIndicator(
            modifier = modifier,
            mode = mode,
            pageCount = pageCount,
            maxVisibleIndicator = maxVisibleIndicator,
            currentPageProvider = { currentPage },
            colors = colors,
        )
    }
}

@Composable
private fun PagerIndicator(
    modifier: Modifier = Modifier,
    mode: AccorHorizontalPagerIndicatorMode,
    maxVisibleIndicator: Int,
    pageCount: Int,
    currentPageProvider: () -> Int,
    colors: AccorHorizontalPagerIndicatorColors,
) {
    val density = LocalDensity.current
    val indicatorScrollState = rememberLazyListState()
    val selectedIndicatorColor = colors.getSelectedColor()
    val unselectedIndicatorColor = colors.getUnselectedColor()
    val currentPage = currentPageProvider()
    val indicatorCornerRadiusPx = density.run { LARGE_HEIGHT.dp.toPx() }
    val lazyRowWidth = if (mode == AccorHorizontalPagerIndicatorMode.CIRCLE) {
        (CIRCLE_SIZE * maxVisibleIndicator + (INDICATOR_PADDING * 2) * maxVisibleIndicator).dp
    } else {
        (LARGE_WIDTH * maxVisibleIndicator + INDICATOR_PADDING * maxVisibleIndicator).dp
    }

    LaunchedEffect(
        key1 = currentPage,
        block = {
            val lastVisibleIndex = indicatorScrollState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            val firstVisibleItemIndex = indicatorScrollState.layoutInfo.visibleItemsInfo.firstOrNull()?.index ?: 0

            if (currentPage > lastVisibleIndex - 1) {
                indicatorScrollState.animateScrollToItem(firstVisibleItemIndex + 1)
            } else if (currentPage <= firstVisibleItemIndex + 1) {
                indicatorScrollState.animateScrollToItem((currentPage - 1).coerceAtLeast(0))
            }
        }
    )

    AccorLazyRow(
        state = indicatorScrollState,
        modifier = modifier.width(lazyRowWidth),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        userScrollEnabled = false,
    ) {
        repeat(pageCount) { iteration ->
            item(key = "item$iteration") {
                Canvas(
                    modifier = Modifier
                        .padding(mode.canvaPaddingValues)
                        .size(mode.canvaSize)
                ) {
                    val color = if (currentPage == iteration) {
                        selectedIndicatorColor
                    } else {
                        unselectedIndicatorColor
                    }

                    when (mode) {
                        AccorHorizontalPagerIndicatorMode.LARGE -> drawRoundRect(
                            color = color,
                            cornerRadius = CornerRadius(indicatorCornerRadiusPx),
                        )

                        AccorHorizontalPagerIndicatorMode.CIRCLE -> drawCircle(color = color)
                        AccorHorizontalPagerIndicatorMode.STEPPER,
                        AccorHorizontalPagerIndicatorMode.LARGE_ANIMATED,
                            -> { /* nothing to do */
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AnimatedPagerIndicator(
    modifier: Modifier = Modifier,
    mode: AccorHorizontalPagerIndicatorMode,
    pageCount: Int,
    fractionProvider: (index: Int) -> Float,
    colors: AccorHorizontalPagerIndicatorColors,
) {
    val density = LocalDensity.current
    val indicatorSpacingPx = density.run { mode.canvaPaddingValues.getStart().toPx() }
    val selectedIndicatorWidthPx = density.run { mode.canvaSize.width.toPx() }
    val unselectedIndicatorWidth = 12.dp
    val unselectedIndicatorWidthPx = density.run { unselectedIndicatorWidth.toPx() }
    val selectedIndicatorColor = colors.getSelectedColor()
    val unselectedIndicatorColor = colors.getUnselectedColor()
    val indicatorHeight = 4.dp
    val indicatorCornerRadiusPx = density.run { indicatorHeight.toPx() }

    Canvas(
        modifier = modifier
            .size(
                width = unselectedIndicatorWidth * (pageCount - 1) +
                    mode.canvaSize.width + mode.canvaPaddingValues.getStart() * (pageCount - 1),
                height = indicatorHeight,
            )
            .flipHorizontallyIfRtl(),
    ) {
        val indicatorFractions = List(pageCount) {
            fractionProvider(it)
                .let { fraction -> if (fraction <= -1F) 0F else 1F - fraction.absoluteValue }
                .coerceIn(0F, 1F)
        }

        repeat(pageCount) { index ->
            val startPadding = if (index > 0) {
                indicatorFractions.take(index).sumOf { fraction ->
                    lerp(
                        start = unselectedIndicatorWidthPx,
                        stop = selectedIndicatorWidthPx,
                        fraction = fraction,
                    ).plus(indicatorSpacingPx).toDouble()
                }.toFloat()
            } else {
                0F
            }

            drawRoundRect(
                color = androidx.compose.ui.graphics.lerp(
                    start = unselectedIndicatorColor,
                    stop = selectedIndicatorColor,
                    fraction = indicatorFractions[index],
                ),
                topLeft = Offset(x = startPadding, y = 0F),
                size = this.size.copy(
                    width = lerp(
                        start = unselectedIndicatorWidthPx,
                        stop = selectedIndicatorWidthPx,
                        fraction = indicatorFractions[index],
                    ),
                ),
                cornerRadius = CornerRadius(indicatorCornerRadiusPx),
            )
        }
    }
}

@Composable
private fun StepperIndicator(
    modifier: Modifier = Modifier,
    currentPage: Int,
    pageCount: Int,
    colors: AccorHorizontalPagerIndicatorColors,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        repeat(pageCount) { index ->
            val percent by rememberAnimatable(initialValue = 0f)
            LaunchedEffect(currentPage) {
                percent.snapTo(0f)
                if (index == currentPage) {
                    percent.accorAnimateTo(
                        targetValue = 1f,
                        animationSpec = tween(durationMillis = STEPPER_ANIM_DURATION_MS),
                    )
                }
            }
            LinearProgressIndicator(
                modifier = Modifier
                    .height(STEPPER_HEIGHT.dp)
                    .weight(1f)
                    .clip(linearProgressIndicator),
                trackColor = colors.getUnselectedColor(),
                color = colors.getSelectedColor(),
                drawStopIndicator = {},
                progress = {
                    when {
                        index < currentPage -> 1f
                        index > currentPage -> 0f
                        else -> percent.value
                    }
                },
            )
        }
    }
}

enum class AccorHorizontalPagerIndicatorMode(
    val canvaPaddingValues: PaddingValues,
    val canvaSize: DpSize,
) {

    LARGE_ANIMATED(
        canvaPaddingValues = PaddingValues(all = (INDICATOR_PADDING / 2).dp),
        canvaSize = DpSize(width = LARGE_WIDTH.dp, height = LARGE_HEIGHT.dp),
    ),
    LARGE(
        canvaPaddingValues = PaddingValues(vertical = INDICATOR_PADDING.dp, horizontal = (INDICATOR_PADDING / 2).dp),
        canvaSize = DpSize(width = LARGE_WIDTH.dp, height = LARGE_HEIGHT.dp),
    ),
    CIRCLE(
        canvaPaddingValues = PaddingValues(all = INDICATOR_PADDING.dp),
        canvaSize = DpSize(width = CIRCLE_SIZE.dp, height = CIRCLE_SIZE.dp),
    ),
    STEPPER(
        canvaPaddingValues = PaddingValues(all = 0.dp),
        canvaSize = DpSize(width = 0.dp, height = STEPPER_HEIGHT.dp),
    ),
}

sealed interface AccorHorizontalPagerIndicatorColors {

    data object Focus : AccorHorizontalPagerIndicatorColors

    data object Inverse : AccorHorizontalPagerIndicatorColors

    data object Loyalty : AccorHorizontalPagerIndicatorColors

    data class Custom(
        val selectedColor: Color,
        val unselectedColor: Color,
    ) : AccorHorizontalPagerIndicatorColors

    @Composable
    fun getSelectedColor(): Color = when (this) {
        is Focus -> AccorColor.NewColors.Link
        is Inverse -> AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
        is Loyalty -> AccorColor.NewColors.Loyalty
        is Custom -> selectedColor
    }

    @Composable
    fun getUnselectedColor(): Color = when (this) {
        is Focus -> AccorColor.NewColors.OutlineHigh
        is Inverse -> AccorColor.NewColors.OutlineLow
        is Loyalty -> AccorColor.NewColors.OutlineHigh
        is Custom -> unselectedColor
    }
}

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        val pagerState = rememberPagerState { 3 }

        Column(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background)
                .padding(bottom = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AccorHorizontalPager(
                state = pagerState,
                pageSpacing = 8.dp,
                contentPadding = PaddingValues(8.dp),
            ) { pageModifier, index ->
                Spacer(
                    modifier = pageModifier
                        .height(40.dp)
                        .background(
                            when (index) {
                                0 -> AccorColor.NewColors.OfferContainerLow
                                1 -> AccorColor.NewColors.LoyaltyContainerLow
                                else -> AccorColor.NewColors.AccentContainerLow
                            }
                        ),
                )
            }
            AccorHorizontalPagerIndicator(
                pagerState = pagerState,
                mode = AccorHorizontalPagerIndicatorMode.LARGE_ANIMATED
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorHorizontalPagerIndicator(pagerState = pagerState, mode = AccorHorizontalPagerIndicatorMode.CIRCLE)
        }
    }
}

private const val CIRCLE_SIZE = 8
private const val LARGE_WIDTH = 20
private const val LARGE_HEIGHT = 4
private const val INDICATOR_PADDING = 8
private const val STEPPER_HEIGHT = 3
private const val STEPPER_ANIM_DURATION_MS = 800
