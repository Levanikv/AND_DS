package com.accor.designsystem.carousel

import androidx.annotation.FloatRange
import androidx.compose.animation.core.EaseOutBack
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.snapTo
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.accor.designsystem.compose.utils.isLargeScreen
import com.accor.designsystem.compose.utils.isRtl
import com.accor.designsystem.compose.utils.largeScreenMinWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.toDp
import com.accor.designsystem.compose.utils.toPx
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import com.accor.designsystem.core.compose.utils.rememberAnimatable
import kotlinx.coroutines.launch
import kotlin.math.min

private enum class DragValue {
    Start,
    Center,
    End
}

private const val MAX_DISPLAYABLE_ITEMS = 3
private const val HEIGHT_8BY10_RATIO = 1.25f
private const val HEIGHT_13BY5_RATIO = 5f / 13f
private const val HEIGHT_16BY9_RATIO = 9f / 16f

enum class CarouselPrefetchMode {
    NONE,
    LEFT,
    RIGHT
}

data class InfiniteCarouselConfig(
    val itemsSize: Int,
    val pageWidth: Dp = Dp.Unspecified,
    val pageWidthPx: Float = Float.NaN,
    val pageHeight: Dp = Dp.Unspecified,
    val pageAnimationSpecs: PageAnimationSpecs = PageAnimationSpecs.Normal(),
) {

    val carouselMode: InfiniteCarouselMode = pageAnimationSpecs.getCarouselMode(itemsSize, pageWidthPx)
}

sealed class PageAnimationSpecs {

    data class Normal(
        val startingOffsetX: Float = 0f,
        val backgroundScale: Float = 0f,
    ) : PageAnimationSpecs() {

        override fun getCarouselMode(
            itemsSize: Int,
            itemWidth: Float,
        ) = InfiniteCarouselMode.normal(
            size = itemsSize,
            startingOffsetX = startingOffsetX,
            backgroundScale = backgroundScale,
            itemWidth = itemWidth,
        )
    }

    data class Rotate(
        val startingOffsetX: Float = 0f,
        val startingRotationZ: Float = 0f,
        val backgroundScale: Float = 0f,
    ) : PageAnimationSpecs() {

        override fun getCarouselMode(
            itemsSize: Int,
            itemWidth: Float,
        ) = InfiniteCarouselMode.rotate(
            size = itemsSize,
            startingOffsetX = startingOffsetX,
            backgroundScale = backgroundScale,
            startingRotationZ = startingRotationZ,
        )
    }

    abstract fun getCarouselMode(
        itemsSize: Int,
        itemWidth: Float,
    ): InfiniteCarouselMode
}

object AccorInfiniteCarouselDefaults {

    /**
     * For large screen, page width is fixed to 255.dp
     * height is fixed with a 8:10 ratio of the width
     *
     * For other screens, page width is fixed to 70 percent of the available space ( Screen width minus
     * standard horizontal padding )
     * height is fixed with a 8:10 ratio of the width
     */
    @Composable
    fun normalCarouselConfig(
        itemsSize: Int,
        @FloatRange(0.0, 1.0)
        backgroundScale: Float = 0.9f,
        @FloatRange(0.0, 1.0)
        cardWidthRatio: Float = 0.7f,
    ): InfiniteCarouselConfig {
        val currentConfiguration = LocalConfiguration.current
        val screenWidthDp = currentConfiguration.screenWidthDp.dp
        val horizontalPadding = 16.dp
        val isLargeScreen = isLargeScreen()
        val availableWidth = (screenWidthDp - horizontalPadding.times(2)).toPx()
        val backgroundCardOffsetXRatio = (1f - cardWidthRatio) / 2f
        val largeScreenWidth = largeScreenMinWidth()
        val largeScreenWidthPx = largeScreenMinWidth().toPx()
        return when {
            // 13:5 ratio
            isLargeScreen && itemsSize == 1 -> {
                InfiniteCarouselConfig(
                    itemsSize = itemsSize,
                    pageWidth = largeScreenWidth,
                    pageWidthPx = largeScreenWidthPx,
                    pageHeight = (largeScreenWidth.toPx() * HEIGHT_13BY5_RATIO).toDp(),
                    pageAnimationSpecs = PageAnimationSpecs.Normal(),
                )
            }
            // 16:9 ratio
            !isLargeScreen && itemsSize == 1 -> InfiniteCarouselConfig(
                itemsSize = itemsSize,
                pageWidth = availableWidth.toDp(),
                pageWidthPx = availableWidth,
                pageHeight = (availableWidth * HEIGHT_16BY9_RATIO).toDp(),
                pageAnimationSpecs = PageAnimationSpecs.Normal(),
            )
            // 13:5 ratio
            isLargeScreen && itemsSize == 2 -> {
                val pageWidth = largeScreenWidthPx * cardWidthRatio
                InfiniteCarouselConfig(
                    itemsSize = itemsSize,
                    pageWidth = pageWidth.toDp(),
                    pageWidthPx = pageWidth,
                    pageHeight = (pageWidth * HEIGHT_13BY5_RATIO).toDp(),
                    pageAnimationSpecs = PageAnimationSpecs.Normal(
                        startingOffsetX = largeScreenWidthPx * backgroundCardOffsetXRatio,
                        backgroundScale = backgroundScale
                    ),
                )
            }
            // 8:10 ratio
            !isLargeScreen && itemsSize == 2 -> {
                val pageWidth = availableWidth * cardWidthRatio
                InfiniteCarouselConfig(
                    itemsSize = itemsSize,
                    pageWidth = pageWidth.toDp(),
                    pageWidthPx = pageWidth,
                    pageHeight = (pageWidth * HEIGHT_8BY10_RATIO).toDp(),
                    pageAnimationSpecs = PageAnimationSpecs.Normal(
                        startingOffsetX = availableWidth * backgroundCardOffsetXRatio,
                        backgroundScale = backgroundScale
                    ),
                )
            }
            // 13:5 ratio
            isLargeScreen && itemsSize >= MAX_DISPLAYABLE_ITEMS -> {
                val pageWidth = largeScreenWidthPx * cardWidthRatio
                InfiniteCarouselConfig(
                    itemsSize = itemsSize,
                    pageWidth = pageWidth.toDp(),
                    pageWidthPx = pageWidth,
                    pageHeight = (pageWidth * HEIGHT_13BY5_RATIO).toDp(),
                    pageAnimationSpecs = PageAnimationSpecs.Normal(
                        startingOffsetX = largeScreenWidthPx * backgroundCardOffsetXRatio,
                        backgroundScale = backgroundScale
                    ),
                )
            }
            // 8:10 ratio
            !isLargeScreen && itemsSize >= MAX_DISPLAYABLE_ITEMS -> {
                val pageWidth = availableWidth * cardWidthRatio
                InfiniteCarouselConfig(
                    itemsSize = itemsSize,
                    pageWidth = pageWidth.toDp(),
                    pageWidthPx = pageWidth,
                    pageHeight = (pageWidth * HEIGHT_8BY10_RATIO).toDp(),
                    pageAnimationSpecs = PageAnimationSpecs.Normal(
                        startingOffsetX = availableWidth * backgroundCardOffsetXRatio,
                        backgroundScale = backgroundScale
                    ),
                )
            }

            else -> InfiniteCarouselConfig(
                itemsSize = itemsSize,
            )
        }
    }
}

@Suppress("CyclomaticComplexMethod", "MagicNumber")
@Composable
fun AccorInfiniteCarousel(
    modifier: Modifier = Modifier,
    isAnimationLaunchable: Boolean = false,
    config: InfiniteCarouselConfig,
    startingIndex: Int = 0,
    infiniteCarouselPositionSaverPolicy: InfiniteCarouselPositionSaverPolicy = InfiniteCarouselPositionSaverPolicy.NONE,
    isRtl: Boolean = isRtl(),
    onPageSelected: (page: Int) -> Unit = {},
    pageContent: @Composable BoxScope.(page: Int, isInForeground: Boolean) -> Unit,
) {
    val currentOnPageSelected by rememberUpdatedState(onPageSelected)
    val pageStateHelper by rememberInfiniteCarouselPageStateHelper(
        size = config.itemsSize,
        isRtl = isRtl,
        startingIndex = startingIndex,
        policy = infiniteCarouselPositionSaverPolicy,
        onPageSelected = currentOnPageSelected,
    )
    val configuration = LocalConfiguration.current
    val screenWidthPx = configuration.screenWidthDp.dp.toPx()
    val demiScreenWidthPx = screenWidthPx / 2
    val scrollOffsetLimit = min(demiScreenWidthPx, config.pageWidth.toPx())
    val demiScrollOffsetLimit = scrollOffsetLimit / 2
    val anchoredDraggableState = remember(scrollOffsetLimit) {
        AnchoredDraggableState(
            initialValue = DragValue.Center,
            anchors = DraggableAnchors {
                DragValue.Start at -2 * scrollOffsetLimit
                DragValue.Center at 0f
                DragValue.End at 2 * scrollOffsetLimit
            },
        )
    }

    // Need to disable drag due to anchoredDraggableState "animation" sometimes restarting just after it stops
    // Doesn't work if you manage to restart a drag close to another ( More reproducible on tablet and smartphone in
    // landscape mode )
    var dragEnabled by remember {
        mutableStateOf(true)
    }
    val carouselInfos by remember(config.carouselMode) {
        derivedStateOf {
            val scrollOffset = anchoredDraggableState.offset
            when {
                scrollOffset == 0f -> config.carouselMode.default
                scrollOffset < 0f && scrollOffset > -demiScrollOffsetLimit -> config.carouselMode.negativeFirstPart
                scrollOffset < -demiScrollOffsetLimit && scrollOffset >= -scrollOffsetLimit
                    -> config.carouselMode.negativeSecondPart

                scrollOffset < -scrollOffsetLimit -> config.carouselMode.negativeThirdPart
                scrollOffset > 0f && scrollOffset < demiScrollOffsetLimit -> config.carouselMode.positiveFirstPart
                scrollOffset > demiScrollOffsetLimit && scrollOffset <= scrollOffsetLimit
                    -> config.carouselMode.positiveSecondPart

                scrollOffset > scrollOffsetLimit -> config.carouselMode.positiveThirdPart
                else -> config.carouselMode.default
            }
        }
    }

    LaunchedEffect(carouselInfos.shouldPrefetch) {
        when (carouselInfos.shouldPrefetch) {
            CarouselPrefetchMode.NONE -> {
                // Nothing to do
            }

            CarouselPrefetchMode.LEFT -> {
                pageStateHelper.prefetchLeftSwap()
            }

            CarouselPrefetchMode.RIGHT -> {
                pageStateHelper.prefetchRightSwap()
            }
        }
    }

    LaunchedEffect(
        anchoredDraggableState.isAnimationRunning,
        anchoredDraggableState.targetValue,
        anchoredDraggableState.currentValue,
        anchoredDraggableState.offset,
    ) {
        when {
            anchoredDraggableState.targetValue == DragValue.Start &&
                !anchoredDraggableState.isAnimationRunning &&
                anchoredDraggableState.offset == -2 * scrollOffsetLimit -> {
                pageStateHelper.leftSwap()
                anchoredDraggableState.snapTo(DragValue.Center)
                dragEnabled = false
            }

            anchoredDraggableState.targetValue == DragValue.Center &&
                !anchoredDraggableState.isAnimationRunning &&
                anchoredDraggableState.currentValue == DragValue.Center -> {
                if (!dragEnabled) {
                    pageStateHelper.endAll()
                    dragEnabled = true
                }
            }

            anchoredDraggableState.targetValue == DragValue.End &&
                !anchoredDraggableState.isAnimationRunning &&
                anchoredDraggableState.offset == 2 * scrollOffsetLimit -> {
                pageStateHelper.rightSwap()
                anchoredDraggableState.snapTo(DragValue.Center)
                dragEnabled = false
            }
        }
    }
    val customHeightSize = -configuration.screenHeightDp.dp.toPx() / 3
    val customWidthSize = -configuration.screenWidthDp.dp.toPx() / 4
    val heightAnimation by rememberAnimatable(customHeightSize)
    val widthAnimation by rememberAnimatable(customWidthSize)
    val widthCenteredCardAnimation by rememberAnimatable(0f)
    val density = LocalDensity.current
    LaunchedEffect(isAnimationLaunchable) {
        if (isAnimationLaunchable) {
            launch {
                heightAnimation.accorAnimateTo(
                    targetValue = 0f,
                    animationSpec = tween(
                        durationMillis = 1000,
                        easing = EaseOutBack,
                    ),
                )
            }
            launch {
                widthAnimation.accorAnimateTo(
                    targetValue = 0f,
                    animationSpec = tween(
                        durationMillis = 1000,
                        easing = EaseOutBack,
                    ),
                )
                widthCenteredCardAnimation.accorAnimateTo(
                    targetValue = 100f,
                    animationSpec = tween(
                        durationMillis = 500,
                    ),
                )
                widthCenteredCardAnimation.accorAnimateTo(
                    targetValue = 0f,
                    animationSpec = tween(
                        durationMillis = 500,
                    ),
                )
            }
        } else
            density.run {
                heightAnimation.snapTo(customHeightSize)
                widthAnimation.snapTo(customWidthSize)
                widthCenteredCardAnimation.snapTo(0f)
            }
    }
    Box(
        modifier = modifier
            .onlyIf(config.itemsSize > 1) {
                anchoredDraggable(
                    enabled = dragEnabled,
                    orientation = Orientation.Horizontal,
                    state = anchoredDraggableState,
                )
            },
    ) {
        repeat(MAX_DISPLAYABLE_ITEMS) { index ->
            val pageIndex = pageStateHelper.pageContentInfos.getIndex(index)
            if (pageIndex != -1) {
                Box(
                    modifier = Modifier
                        .onlyIf(isAnimationLaunchable) {
                            graphicsLayer {
                                when (index) {
                                    0 -> {
                                        translationX = widthAnimation.value
                                        translationY = heightAnimation.value
                                    }

                                    1 -> {
                                        translationY = heightAnimation.value
                                        if (config.itemsSize > 1)
                                            translationX = widthCenteredCardAnimation.value
                                    }

                                    2 -> {
                                        translationX = -widthAnimation.value
                                        translationY = heightAnimation.value
                                    }
                                }
                            }
                        }
                        .size(config.pageWidth, config.pageHeight)
                        .align(Alignment.Center)
                        .zIndex(
                            carouselInfos.getPageInfos(index)?.zIndex ?: Float.MIN_VALUE
                        )
                        .graphicsLayer {
                            carouselInfos.getPageInfos(index)?.transform?.invoke(
                                this,
                                anchoredDraggableState.offset,
                                demiScrollOffsetLimit,
                                carouselInfos.getScrollFraction(
                                    anchoredDraggableState.offset,
                                    demiScrollOffsetLimit,
                                ),
                            )
                        },
                ) {
                    pageContent(pageIndex, carouselInfos.foregroundIndex == index)
                }
            }
        }
    }
}
