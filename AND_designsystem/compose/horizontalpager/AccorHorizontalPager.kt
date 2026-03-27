package com.accor.designsystem.compose.horizontalpager

import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.EaseOutBounce
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.keyframes
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.TargetedFlingBehavior
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerScope
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.coerceAtMost
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.unit.min
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.sameHeight.AccorSameHeightState
import com.accor.designsystem.compose.modifier.sameHeight.accorSameHeight
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.getBottom
import com.accor.designsystem.compose.utils.getEnd
import com.accor.designsystem.compose.utils.getScreenWidthDp
import com.accor.designsystem.compose.utils.getStart
import com.accor.designsystem.compose.utils.getTop
import com.accor.designsystem.compose.utils.isLargeScreen
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import com.accor.designsystem.core.compose.utils.rememberAnimatable
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.delay
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

@Composable
@Suppress("CyclomaticComplexMethod", "NestedBlockDepth")
fun AccorHorizontalPager(
    modifier: Modifier = Modifier,
    state: PagerState,
    mode: AccorHorizontalPagerMode = AccorHorizontalPagerMode.Full,
    contentPadding: PaddingValues = PaddingValues(),
    parentWidth: Dp = getScreenWidthDp(),
    verticalAlignment: Alignment.Vertical = Alignment.Top,
    userScrollEnabled: Boolean = true,
    key: ((index: Int) -> Any)? = null,
    beyondViewportPageCount: Int = PagerDefaults.BeyondViewportPageCount,
    shouldAnimate: Boolean = false,
    animation: HorizontalPagerAnimation = HorizontalPagerAnimation.None,
    onAnimationCompleted: () -> Unit = {},
    pageSameHeight: Boolean = false,
    pageSpacing: Dp = 0.dp,
    content: @Composable (pageModifier: Modifier, index: Int) -> Unit,
) {
    if (state.pageCount == 0) return
    val sameHeightState = remember { AccorSameHeightState() }
    if (mode is AccorHorizontalPagerMode.Full || state.pageCount == 1) {
        AccorHorizontalPager(
            modifier = modifier,
            state = state,
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment,
            key = key,
            pageSpacing = pageSpacing,
            beyondViewportPageCount = beyondViewportPageCount,
            userScrollEnabled = userScrollEnabled,
            shouldAnimate = shouldAnimate,
            animation = animation,
            onAnimationCompleted = onAnimationCompleted,
            pageSize = PageSize.Fixed(
                pageSize = parentWidth - contentPadding.getStart() - contentPadding.getEnd() -
                    if (state.pageCount > 1) pageSpacing else 0.dp,
            ),
        ) { index ->
            content(
                when (mode) {
                    is AccorHorizontalPagerMode.Full -> Modifier.accorFillMaxWidth()
                    is AccorHorizontalPagerMode.Medium, is AccorHorizontalPagerMode.Small -> {
                        if (mode.pageMaxWidth.isSpecified && mode.pageMaxWidth > 0.dp) {
                            Modifier.requiredWidth(mode.pageMaxWidth)
                        } else {
                            Modifier.accorFillMaxWidth()
                        }
                    }
                }.onlyIf(pageSameHeight) { accorSameHeight(state = sameHeightState) },
                index,
            )
        }
    } else {
        val maxWidth = parentWidth - contentPadding.getStart() - contentPadding.getEnd()
        val itemMinWidth = mode.getPageMinWidth()
        val visibleItemsCount = maxWidth
            .div(itemMinWidth.takeIf { it.isSpecified }?.plus(pageSpacing) ?: maxWidth)
            .toInt()
            .coerceIn(1, state.pageCount)
        val spacing = if (visibleItemsCount == 1 && contentPadding.getEnd() == 0.dp) 0.dp else pageSpacing
        val width = maxWidth
            .minus(
                if (visibleItemsCount == state.pageCount) spacing.times(state.pageCount - 1)
                else spacing.times(visibleItemsCount)
            )
            .div(visibleItemsCount)
            .coerceAtLeast(itemMinWidth.takeIf { it.isSpecified } ?: 0.dp)
            .let {
                if (mode.pageMaxWidth.isSpecified && mode.pageMaxWidth > 0.dp) {
                    it.coerceAtMost(mode.pageMaxWidth)
                } else {
                    it
                }
            }

        AccorHorizontalPager(
            modifier = modifier,
            state = state,
            contentPadding = PaddingValues(
                start = min(contentPadding.getStart(), contentPadding.getEnd()),
                top = contentPadding.getTop(),
                end = min(contentPadding.getStart(), contentPadding.getEnd()),
                bottom = contentPadding.getBottom(),
            ),
            verticalAlignment = verticalAlignment,
            pageSpacing = pageSpacing,
            beyondViewportPageCount = beyondViewportPageCount,
            userScrollEnabled = userScrollEnabled,
            shouldAnimate = shouldAnimate,
            animation = animation,
            onAnimationCompleted = onAnimationCompleted,
            pageSize = PageSize.Fixed(width),
        ) { index ->
            content(
                Modifier
                    .accorFillMaxWidth()
                    .onlyIf(pageSameHeight) { accorSameHeight(state = sameHeightState) },
                index,
            )
        }
    }
}

@Composable
private fun AccorHorizontalPager(
    modifier: Modifier = Modifier,
    state: PagerState,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    pageSize: PageSize = PageSize.Fill,
    beyondViewportPageCount: Int = PagerDefaults.BeyondViewportPageCount,
    pageSpacing: Dp = 0.dp,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    flingBehavior: TargetedFlingBehavior = PagerDefaults.flingBehavior(state = state),
    userScrollEnabled: Boolean = true,
    reverseLayout: Boolean = false,
    key: ((index: Int) -> Any)? = null,
    pageNestedScrollConnection: NestedScrollConnection = PagerDefaults.pageNestedScrollConnection(
        state = state,
        orientation = Orientation.Horizontal,
    ),
    snapPosition: SnapPosition = SnapPosition.Start,
    shouldAnimate: Boolean = false,
    animation: HorizontalPagerAnimation = HorizontalPagerAnimation.None,
    onAnimationCompleted: () -> Unit = {},
    pageContent: @Composable PagerScope.(page: Int) -> Unit,
) {
    HorizontalPager(
        modifier = modifier,
        state = state,
        contentPadding = contentPadding,
        pageSize = pageSize,
        beyondViewportPageCount = beyondViewportPageCount,
        pageSpacing = pageSpacing,
        verticalAlignment = verticalAlignment,
        flingBehavior = flingBehavior,
        userScrollEnabled = userScrollEnabled,
        reverseLayout = reverseLayout,
        key = key,
        pageNestedScrollConnection = pageNestedScrollConnection,
        snapPosition = snapPosition,
        pageContent = pageContent,
    )
    AccorHorizontalPagerAnimation(
        state = state,
        animation = animation,
        onAnimationCompleted = onAnimationCompleted,
        shouldAnimate = shouldAnimate,
    )
}

sealed class AccorHorizontalPagerMode(
    val pageMinWidthDefaultScreen: Dp,
    val pageMinWidthLargeScreen: Dp,
    open val pageMaxWidth: Dp,
) {

    data object Full : AccorHorizontalPagerMode(
        pageMinWidthDefaultScreen = Dp.Unspecified,
        pageMinWidthLargeScreen = Dp.Unspecified,
        pageMaxWidth = Dp.Unspecified,
    )

    data class Medium(
        override val pageMaxWidth: Dp = Dp.Unspecified,
    ) : AccorHorizontalPagerMode(
        pageMinWidthDefaultScreen = 300.dp,
        pageMinWidthLargeScreen = 270.dp,
        pageMaxWidth = pageMaxWidth,
    )

    data class Small(
        override val pageMaxWidth: Dp = Dp.Unspecified,
    ) : AccorHorizontalPagerMode(
        pageMinWidthDefaultScreen = 132.dp,
        pageMinWidthLargeScreen = 180.dp,
        pageMaxWidth = pageMaxWidth,
    )

    @Composable
    fun getPageMinWidth(): Dp = if (isLargeScreen()) pageMinWidthLargeScreen else pageMinWidthDefaultScreen
}

sealed class HorizontalPagerAnimation(
    open val delayBeforeAnimation: Duration = Duration.ZERO,
    open val keyFrames: ImmutableList<HorizontalPagerAnimationKeyFrame>,
) {

    data object None : HorizontalPagerAnimation(
        keyFrames = persistentListOf(),
    )

    data class SimpleScroll(
        override val delayBeforeAnimation: Duration = 1.seconds,
    ) : HorizontalPagerAnimation(
        delayBeforeAnimation = delayBeforeAnimation,
        keyFrames = persistentListOf(
            HorizontalPagerAnimationKeyFrame(
                offsetDp = 60.dp,
                timestamp = 300.milliseconds,
                animation = FastOutSlowInEasing,
            ),
            HorizontalPagerAnimationKeyFrame(
                offsetDp = 60.dp,
                timestamp = 1.seconds,
                animation = EaseInOut,
            ),
            HorizontalPagerAnimationKeyFrame(
                offsetDp = 0.dp,
                timestamp = 1.2.seconds,
                animation = EaseOutBounce,
            ),
        ),
    )

    data class DoubleScroll(
        override val delayBeforeAnimation: Duration = 1.seconds,
    ) : HorizontalPagerAnimation(
        delayBeforeAnimation = delayBeforeAnimation,
        keyFrames = persistentListOf(
            HorizontalPagerAnimationKeyFrame(
                offsetDp = 60.dp,
                timestamp = 300.milliseconds,
                animation = FastOutSlowInEasing,
            ),
            HorizontalPagerAnimationKeyFrame(
                offsetDp = 90.dp,
                timestamp = 1.seconds,
                animation = EaseInOut,
            ),
            HorizontalPagerAnimationKeyFrame(
                offsetDp = 0.dp,
                timestamp = 1.4.seconds,
                animation = EaseOutBounce,
            ),
        ),
    )

    data class Custom(
        override val delayBeforeAnimation: Duration = Duration.ZERO,
        override val keyFrames: ImmutableList<HorizontalPagerAnimationKeyFrame>,
    ) : HorizontalPagerAnimation(
        delayBeforeAnimation = delayBeforeAnimation,
        keyFrames = keyFrames,
    )

    data class HorizontalPagerAnimationKeyFrame(
        val offsetDp: Dp,
        val timestamp: Duration,
        val animation: Easing,
    )
}

@Composable
private fun AccorHorizontalPagerAnimation(
    state: PagerState,
    animation: HorizontalPagerAnimation = HorizontalPagerAnimation.SimpleScroll(),
    onAnimationCompleted: () -> Unit = {},
    shouldAnimate: Boolean,
) {
    if (animation == HorizontalPagerAnimation.None) return
    val localDensity = LocalDensity.current
    val rememberedPagerState by rememberUpdatedState(state)
    val offsetX by rememberAnimatable(initialValue = 0f)
    var previousOffsetX by rememberSaveable { mutableFloatStateOf(0f) }
    val delayBeforeAnimation = animation.delayBeforeAnimation.inWholeMilliseconds
    val animationDuration = (animation.keyFrames.lastOrNull()?.timestamp?.inWholeMilliseconds ?: 0L)
    var hasAnimationPlayed by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(shouldAnimate) {
        if (shouldAnimate) {
            hasAnimationPlayed = false
        }
    }

    LaunchedEffect(hasAnimationPlayed) {
        if (!hasAnimationPlayed) {
            offsetX.accorAnimateTo(
                targetValue = 0f,
                initialVelocity = 0f,
                animationSpec = keyframes {
                    delayMillis = delayBeforeAnimation.toInt()
                    durationMillis = animationDuration.toInt()
                    animation.keyFrames.forEach { keyFrame ->
                        with(localDensity) { keyFrame.offsetDp.toPx() } at
                            keyFrame.timestamp.inWholeMilliseconds.toInt() using
                            keyFrame.animation
                    }
                }
            )
        }
    }
    LaunchedEffect(Unit) {
        delay(delayBeforeAnimation + animationDuration)
        onAnimationCompleted()
        hasAnimationPlayed = true
    }
    LaunchedEffect(Unit) {
        snapshotFlow { offsetX.value }
            .collect { newOffset ->
                rememberedPagerState.scroll {
                    this.scrollBy(newOffset - previousOffsetX)
                    previousOffsetX = newOffset
                }
            }
    }
}

@Preview
@Composable
private fun FullPreview() {
    AccorTheme {
        val items = listOf(
            Color.Yellow.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Red.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Blue.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Green.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
        )

        Column(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
        ) {
            AccorText(
                text = AccorTextValue.String("Item Width = FULL"),
                style = AccorTextStyle.Title1,
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorText(
                text = AccorTextValue.String("Sans contentPadding"),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "",
            )
            AccorHorizontalPager(
                modifier = Modifier.accorFillMaxWidth(),
                mode = AccorHorizontalPagerMode.Full,
                state = rememberPagerState { 4 },
            ) { pageModifier, index ->
                val (tint, painter) = items[index]

                AccorImage(
                    modifier = pageModifier
                        .accorFillMaxWidth()
                        .height(100.dp)
                        .drawWithContent {
                            drawContent()
                            drawRect(tint)
                        },
                    contentScale = ContentScale.Crop,
                    painter = painter,
                    contentDescription = null,
                    testTagComponent = "",
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            AccorText(
                text = AccorTextValue.String("Avec contentPadding"),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "",
            )
            AccorHorizontalPager(
                modifier = Modifier.accorFillMaxWidth(),
                mode = AccorHorizontalPagerMode.Full,
                state = rememberPagerState { 4 },
                contentPadding = PaddingValues(horizontal = 30.dp),
            ) { pageModifier, index ->
                val (tint, painter) = items[index]

                AccorImage(
                    modifier = pageModifier
                        .accorFillMaxWidth()
                        .height(100.dp)
                        .drawWithContent {
                            drawContent()
                            drawRect(tint)
                        },
                    contentScale = ContentScale.Crop,
                    painter = painter,
                    contentDescription = null,
                    testTagComponent = "",
                )
            }
        }
    }
}

@Preview
@Composable
private fun MediumPreview() {
    AccorTheme {
        val items = listOf(
            Color.Yellow.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Red.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Blue.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Green.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
        )

        Column(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
        ) {
            AccorText(
                text = AccorTextValue.String("Item Width = MEDIUM"),
                style = AccorTextStyle.Title1,
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorText(
                text = AccorTextValue.String("Sans contentPadding"),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "",
            )
            AccorHorizontalPager(
                modifier = Modifier.accorFillMaxWidth(),
                mode = AccorHorizontalPagerMode.Medium(),
                state = rememberPagerState { 4 },
            ) { pageModifier, index ->
                val (tint, painter) = items[index]

                AccorImage(
                    modifier = pageModifier
                        .accorFillMaxWidth()
                        .height(100.dp)
                        .drawWithContent {
                            drawContent()
                            drawRect(tint)
                        },
                    contentScale = ContentScale.Crop,
                    painter = painter,
                    contentDescription = null,
                    testTagComponent = "",
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            AccorText(
                text = AccorTextValue.String("Avec contentPadding"),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "",
            )
            AccorHorizontalPager(
                modifier = Modifier.accorFillMaxWidth(),
                mode = AccorHorizontalPagerMode.Medium(),
                state = rememberPagerState { 4 },
                contentPadding = PaddingValues(horizontal = 30.dp),
            ) { pageModifier, index ->
                val (tint, painter) = items[index]

                AccorImage(
                    modifier = pageModifier
                        .accorFillMaxWidth()
                        .height(100.dp)
                        .drawWithContent {
                            drawContent()
                            drawRect(tint)
                        },
                    contentScale = ContentScale.Crop,
                    painter = painter,
                    contentDescription = null,
                    testTagComponent = "",
                )
            }
        }
    }
}

@Preview
@Composable
private fun SmallPreview() {
    AccorTheme {
        val items = listOf(
            Color.Yellow.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Red.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Blue.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
            Color.Green.copy(alpha = 0.3F) to painterResource(R.drawable.placeholder_16_9),
        )

        Column(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
        ) {
            AccorText(
                text = AccorTextValue.String("Item Width = SMALL"),
                style = AccorTextStyle.Title1,
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorText(
                text = AccorTextValue.String("Sans contentPadding"),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "",
            )
            AccorHorizontalPager(
                modifier = Modifier.accorFillMaxWidth(),
                mode = AccorHorizontalPagerMode.Small(),
                state = rememberPagerState { 4 },
            ) { pageModifier, index ->
                val (tint, painter) = items[index]

                AccorImage(
                    modifier = pageModifier
                        .accorFillMaxWidth()
                        .height(100.dp)
                        .drawWithContent {
                            drawContent()
                            drawRect(tint)
                        },
                    contentScale = ContentScale.Crop,
                    painter = painter,
                    contentDescription = null,
                    testTagComponent = "",
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            AccorText(
                text = AccorTextValue.String("Avec contentPadding"),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "",
            )
            AccorHorizontalPager(
                modifier = Modifier.accorFillMaxWidth(),
                mode = AccorHorizontalPagerMode.Small(),
                state = rememberPagerState { 4 },
                contentPadding = PaddingValues(horizontal = 30.dp),
            ) { pageModifier, index ->
                val (tint, painter) = items[index]

                AccorImage(
                    modifier = pageModifier
                        .accorFillMaxWidth()
                        .height(100.dp)
                        .drawWithContent {
                            drawContent()
                            drawRect(tint)
                        },
                    contentScale = ContentScale.Crop,
                    painter = painter,
                    contentDescription = null,
                    testTagComponent = "",
                )
            }
        }
    }
}
