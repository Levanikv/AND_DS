@file:Suppress("TooManyFunctions")

package com.accor.designsystem.compose.utils

import android.annotation.SuppressLint
import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import android.os.Build
import android.os.SystemClock
import androidx.annotation.ChecksSdkIntAtLeast
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.lerp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewmodel.compose.SavedStateHandleSaveableApi
import androidx.lifecycle.viewmodel.compose.saveable
import com.accor.designsystem.compose.topappbar.TopAppBarHeight
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import kotlin.properties.PropertyDelegateProvider
import kotlin.properties.ReadWriteProperty

fun Color.isLight() = this.luminance() > COLOR_LUMINANCE_THRESHOLD

fun Modifier.accorFillMaxWidth(supportLargeScreen: Boolean = false, fraction: Float = 1F): Modifier =
    if (supportLargeScreen) {
        this.width(largeScreenMinWidth() * fraction)
    } else {
        this.fillMaxWidth(fraction)
    }

fun Modifier.accorFillMaxHeight(fraction: Float = 1F): Modifier = this.fillMaxHeight(fraction)

fun Modifier.accorFillMaxSize(supportLargeScreen: Boolean = false, fraction: Float = 1F): Modifier =
    this
        .accorFillMaxWidth(supportLargeScreen = supportLargeScreen, fraction = fraction)
        .accorFillMaxHeight(fraction = fraction)

@Suppress("UnnecessaryComposedModifier")
fun Modifier.accorHeaderHeight(additionalHeight: Dp = 0.dp): Modifier = composed {
    Modifier.height(headerHeight() + additionalHeight)
}

@Suppress("UnnecessaryComposedModifier")
fun Modifier.accorHeaderPadding(additionalPadding: Dp = 0.dp): Modifier = composed {
    Modifier.padding(top = headerHeight() + additionalPadding)
}

@Suppress("UnnecessaryComposedModifier")
fun Modifier.onlyIf(
    condition: Boolean,
    action: @Composable Modifier.() -> Modifier,
): Modifier = composed {
    if (condition) {
        action()
    } else {
        this
    }
}

@Suppress("UnnecessaryComposedModifier")
fun <T> Modifier.onlyIfNotNull(
    value: T?,
    action: @Composable Modifier.(T) -> Modifier,
): Modifier = composed {
    if (value != null) {
        action(value)
    } else {
        this
    }
}

@Suppress("UnnecessaryComposedModifier")
fun Modifier.onlyIfElse(
    condition: Boolean,
    ifAction: @Composable Modifier.() -> Modifier,
    elseAction: @Composable Modifier.() -> Modifier,
): Modifier = composed {
    if (condition) {
        ifAction()
    } else {
        elseAction()
    }
}

@Suppress("UnnecessaryComposedModifier")
fun Modifier.flipHorizontallyIfRtl(): Modifier = composed {
    if (isRtl()) {
        scale(scaleX = -1F, scaleY = 1F)
    } else {
        this
    }
}

@ChecksSdkIntAtLeast(api = Build.VERSION_CODES.S)
fun isBlurAvailable() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

@SuppressLint("UnnecessaryComposedModifier")
fun Modifier.accorBlur(
    radius: Dp = 1.dp,
): Modifier = composed {
    if (isBlurAvailable()) blur(radius) else this
}

@SuppressLint("UnnecessaryComposedModifier")
fun Modifier.multipleClickable(clicks: Int, action: () -> Unit): Modifier = composed {
    var timestampFirstClick = 0L
    var clickCount = 0
    val multipleClickMaxDuration = MULTIPLE_CLICK_MAX_DURATION

    fun isFirstClick() = clickCount == 0
    fun isNewClickSeries() = SystemClock.elapsedRealtime() - timestampFirstClick > multipleClickMaxDuration
    fun isClickPartOfCurrentSeries() =
        SystemClock.elapsedRealtime() - timestampFirstClick <= multipleClickMaxDuration

    Modifier.clickable(
        interactionSource = remember { MutableInteractionSource() },
        indication = null,
    ) {
        when {
            isFirstClick() || isNewClickSeries() -> {
                timestampFirstClick = SystemClock.elapsedRealtime()
                clickCount = 1
            }

            isClickPartOfCurrentSeries() -> clickCount++
            else -> clickCount = 0
        }
        if (clickCount >= clicks) action()
    }
}

@Composable
fun isLargeFont() = LocalAccorFontScale.current.isLarge

@Composable
fun isRtl(): Boolean = LocalLayoutDirection.current == LayoutDirection.Rtl

@Composable
fun isLargeScreen(): Boolean = getScreenWidthDp() >= largeScreenMinWidth()

@Composable
fun isLandscapeScreen(): Boolean = LocalConfiguration.current.orientation == ORIENTATION_LANDSCAPE

@Composable
fun isPhoneInLandscape(): Boolean = isLandscapeScreen()
    && getScreenHeightDp() <= largeScreenMinWidth()

@Composable
fun isPhoneMediumScreen(): Boolean =
    LocalConfiguration.current.smallestScreenWidthDp.dp in mediumScreenMinWidth().rangeUntil(largeScreenMinWidth())
        && getScreenHeightDp() <= largeScreenMinWidth()

@Composable
fun isDeviceSmall(): Boolean =
    LocalConfiguration.current.smallestScreenWidthDp.dp < mediumScreenMinWidth()

@Composable
fun isDeviceMedium(): Boolean =
    LocalConfiguration.current.smallestScreenWidthDp.dp in mediumScreenMinWidth().rangeUntil(largeScreenMinWidth())

@Composable
fun isDeviceMediumOrGreater(): Boolean =
    LocalConfiguration.current.smallestScreenWidthDp.dp >= mediumScreenMinWidth()

@Composable
fun isDeviceLarge(): Boolean =
    LocalConfiguration.current.smallestScreenWidthDp.dp >= largeScreenMinWidth()

fun mediumScreenMinWidth(): Dp = 400.dp

fun largeScreenMinWidth(): Dp = 600.dp

@Composable
fun headerHeight(): Dp {
    val maxWidth = getScreenWidthDp()
    val maxHeight = getScreenHeightDp()

    if (LocalConfiguration.current.orientation == ORIENTATION_LANDSCAPE) {
        // If Landscape, the header must be 1/2 of the screen height
        return maxHeight.div(2)
    }
    val firstWantedHeight = maxWidth.div(HEADER_16_9)
    val secondWantedHeight = 370.dp
    val thirdWantedHeight = maxWidth.div(HEADER_13_5)
    return if (firstWantedHeight.times(2) <= maxHeight) {
        // Screen height is normal, so:
        // Header will be in 16/9 with maxHeight=370dp
        min(secondWantedHeight, firstWantedHeight)
    } else {
        // Screen height is small, so:
        // Header will be in 13/5
        thirdWantedHeight
    }
}

@Composable
fun PaddingValues.add(start: Dp = 0.dp, top: Dp = 0.dp, end: Dp = 0.dp, bottom: Dp = 0.dp) = PaddingValues(
    start = calculateStartPadding(LocalLayoutDirection.current) + start,
    top = calculateTopPadding() + top,
    end = calculateEndPadding(LocalLayoutDirection.current) + end,
    bottom = calculateBottomPadding() + bottom,
)

@Composable
fun PaddingValues.add(paddingValues: PaddingValues) = PaddingValues(
    start = calculateStartPadding(LocalLayoutDirection.current) + paddingValues.getStart(),
    top = calculateTopPadding() + paddingValues.getTop(),
    end = calculateEndPadding(LocalLayoutDirection.current) + paddingValues.getEnd(),
    bottom = calculateBottomPadding() + paddingValues.getBottom(),
)

@Composable
fun PaddingValues.getStart(): Dp = calculateStartPadding(LocalLayoutDirection.current)

@Composable
fun PaddingValues.getTop(): Dp = calculateTopPadding()

@Composable
fun PaddingValues.getEnd(): Dp = calculateEndPadding(LocalLayoutDirection.current)

@Composable
fun PaddingValues.getBottom(): Dp = calculateBottomPadding()

@Composable
fun WindowInsets.getLeft(): Dp = with(LocalDensity.current) {
    getLeft(this, LocalLayoutDirection.current).toDp().coerceAtLeast(0.dp)
}

@Composable
fun WindowInsets.getTop(): Dp = with(LocalDensity.current) {
    getTop(this).toDp().coerceAtLeast(0.dp)
}

@Composable
fun WindowInsets.getRight(): Dp = with(LocalDensity.current) {
    getRight(this, LocalLayoutDirection.current).toDp().coerceAtLeast(0.dp)
}

@Composable
fun WindowInsets.getBottom(): Dp = with(LocalDensity.current) {
    getBottom(this).toDp().coerceAtLeast(0.dp)
}

@Composable
fun rememberDp(initialValue: Dp): MutableState<Dp> = rememberSaveable(
    inputs = arrayOf(initialValue),
    stateSaver = Saver(save = { it.value }, restore = { it.dp }),
) {
    mutableStateOf(initialValue)
}

@Deprecated("Use TextFieldState() instead")
@OptIn(SavedStateHandleSaveableApi::class)
fun SavedStateHandle.textFieldValueSaveable(): PropertyDelegateProvider<Any?, ReadWriteProperty<Any?, TextFieldValue>> =
    saveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue()) }

@Composable
fun animateTextStyleAsState(
    targetValue: TextStyle,
    animationSpec: AnimationSpec<Float> = spring(),
    finishedListener: ((TextStyle) -> Unit)? = null,
): State<TextStyle> {
    val animation = remember { Animatable(0f) }
    var previousTextStyle by remember { mutableStateOf(targetValue) }
    var nextTextStyle by remember { mutableStateOf(targetValue) }
    val textStyleState = remember(animation.value) {
        derivedStateOf {
            lerp(
                previousTextStyle.copy(lineHeight = previousTextStyle.lineHeight.value.coerceAtLeast(0F).sp),
                nextTextStyle.copy(lineHeight = nextTextStyle.lineHeight.value.coerceAtLeast(0F).sp),
                animation.value,
            ).let { it.copy(lineHeight = it.lineHeight.value.coerceAtLeast(0F).sp) }
        }
    }

    LaunchedEffect(targetValue, animationSpec) {
        previousTextStyle = textStyleState.value
        nextTextStyle = targetValue
        animation.snapTo(0f)
        animation.accorAnimateTo(1f, animationSpec)
        finishedListener?.invoke(textStyleState.value)
    }

    return textStyleState
}

@Composable
fun getScreenHeightDp() = LocalWindowInfo.current.containerDpSize.height

@Composable
fun getScreenWidthDp() = LocalWindowInfo.current.containerDpSize.width

@Composable
fun getScreenHeightPx() = getScreenHeightDp().toPx()

@Composable
fun getScreenWidthPx() = getScreenWidthDp().toPx()

@Composable
fun getTopAppBarHeightPx() = with(LocalDensity.current) { TopAppBarHeight.toPx() }

@Composable
fun getDefaultHorizontalPadding(
    additionalPadding: Dp = 0.dp,
    parentWidth: Dp = getScreenWidthDp(),
    baseHorizontalPadding: Dp = 16.dp,
): Dp = if (isLargeScreen()) {
    ((parentWidth - largeScreenMinWidth()) / 2).coerceAtLeast(baseHorizontalPadding) + additionalPadding
} else {
    baseHorizontalPadding + additionalPadding
}

@Composable
fun Int.toDp(): Dp = with(LocalDensity.current) { this@toDp.toDp() }

@Composable
fun Float.toDp(): Dp = with(LocalDensity.current) { this@toDp.toDp() }

@Composable
fun TextUnit.toDp(): Dp = with(LocalDensity.current) { this@toDp.toDp() }

@Composable
fun Dp.toPx(): Float = with(LocalDensity.current) { this@toPx.toPx() }

@Composable
fun Dp.roundToPx(): Int = with(LocalDensity.current) { this@roundToPx.roundToPx() }

@Composable
fun isInPreviewMode() = LocalInspectionMode.current

class OnSafeClick {

    private var lastClickTimeInMillis: Long = 0

    fun onClick(onClick: () -> Unit) {
        if (System.currentTimeMillis() - lastClickTimeInMillis >= DEFAULT_INTERVAL) {
            onClick()
            lastClickTimeInMillis = System.currentTimeMillis()
        }
    }

    companion object {

        private const val DEFAULT_INTERVAL = 500L
    }
}

private const val HEADER_16_9 = 16F / 9F
private const val HEADER_13_5 = 13F / 5F
private const val MULTIPLE_CLICK_MAX_DURATION = 350L
private const val COLOR_LUMINANCE_THRESHOLD = 0.5F
