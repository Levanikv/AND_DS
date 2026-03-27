@file:Suppress("TooManyFunctions")

package com.accor.designsystem.compose.casino

import android.content.res.Configuration
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.CardColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.Loyalty
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.card.AccorCard
import com.accor.designsystem.compose.card.AccorCardDefaults
import com.accor.designsystem.compose.divider.AccorDividerVertical
import com.accor.designsystem.compose.layout.AccorLayout
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.LocalAccorFontScale
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.toDp
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics
import kotlinx.coroutines.delay

@Suppress("CyclomaticComplexMethod")
@Composable
fun AccorCasino(
    modifier: Modifier = Modifier,
    number: Int,
    startAnimation: Boolean = false,
    startValue: Int = 0,
    length: Int = MIN_SIZE,
    onAnimationCompleted: (() -> Unit)? = null,
    autoSize: Boolean = false,
    textColor: Color = Loyalty,
    cardColor: CardColors = AccorCardDefaults.elevatedCardColors(),
) {
    var width by remember { mutableIntStateOf(0) }
    if (LocalAccorFontScale.current.isLarge) {
        AccorText(
            modifier = modifier,
            text = AccorTextValue.String(
                value = number.toString(),
                textAlign = TextAlign.Center,
            ),
            style = AccorTextStyle.Custom(
                textStyle = AccorTypography.h1.copy(color = textColor),
            ),
            testTagComponent = "casino"
        )
        return
    }
    val paddedNumber = number.toString().padStart(
        length = length.coerceAtLeast(MIN_SIZE).coerceAtLeast(startValue.toString().length),
        padChar = PAD_CHAR,
    )
    val paddedStartValue = startValue.toString().padStart(
        length = length.coerceAtLeast(MIN_SIZE).coerceAtLeast(number.toString().length),
        padChar = PAD_CHAR,
    )

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        AccorCard(
            modifier = modifier
                .onlyIf(!autoSize) {
                    wrapContentWidth(Alignment.CenterHorizontally)
                }
                .onlyIf(autoSize) {
                    accorFillMaxWidth()
                        .onPlaced { coordinates ->
                            width = coordinates.size.width
                        }
                }
                .accorClearAndSetSemantics {
                    this.contentDescription = number.toString()
                },
            border = if (!autoSize) BorderStroke(color = AccorColor.NewColors.OutlineLow, width = 1.dp) else null,
            elevation = 0.dp,
            shape = AccorShapes.small,
            testTagComponent = "casino",
            colors = cardColor,
        ) {
            AccorLayout(
                modifier = Modifier
                    .animateContentSize()
                    .onlyIf(autoSize) {
                        accorFillMaxWidth()
                    },
                content = {
                    Row(
                        modifier = Modifier
                            .accorFillMaxWidth()
                            .layoutId("AnimatedCounter")
                            .onlyIf(!autoSize) {
                                padding(horizontal = 10.dp)
                            },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        if (startAnimation) {
                            AnimatedCounter(
                                paddedNumber = paddedNumber,
                                onAnimationCompleted = onAnimationCompleted,
                                autoSize = autoSize,
                                parentWidth = width,
                                textColor = textColor,
                            )
                        } else {
                            InitialCounter(
                                paddedNumber = paddedNumber,
                                paddedStartValue = paddedStartValue,
                                autoSize = autoSize,
                                parentWidth = width,
                                textColor = textColor,
                            )
                        }
                    }
                    AccorText(
                        modifier = Modifier.layoutId("TextCounter"),
                        text = AccorTextValue.String(
                            value = number.toString(),
                            textAlign = TextAlign.Center,
                        ),
                        style = AccorTextStyle.Custom(
                            textStyle = AccorTypography.h1.copy(color = textColor),
                        ),
                        testTagComponent = "number"
                    )
                },
            ) { measurables, constraints ->
                val animatedCounterPlaceable = measurables
                    .firstOrNull { it.layoutId == "AnimatedCounter" }
                    ?.measure(constraints.copy(maxWidth = Constraints.Infinity))
                val textCounterPlaceable = measurables
                    .firstOrNull { it.layoutId == "TextCounter" }
                    ?.measure(constraints)
                val autoSizeWithBigNumber = autoSize && paddedNumber.length > MAX_NUMBER_WITH_ANIMATION
                val notAutoSizeAndOverlaps = !autoSize
                    && ((animatedCounterPlaceable?.width ?: 0) <= 0 ||
                    (animatedCounterPlaceable?.width ?: 0) > constraints.maxWidth)
                val shouldShowTextCounterInsteadOfAnimatedCounter =
                    notAutoSizeAndOverlaps || autoSizeWithBigNumber

                layout(
                    width = if (shouldShowTextCounterInsteadOfAnimatedCounter) textCounterPlaceable?.width ?: 0
                    else animatedCounterPlaceable?.width ?: 0,
                    height = animatedCounterPlaceable?.height ?: 0,
                ) {
                    if (shouldShowTextCounterInsteadOfAnimatedCounter) {
                        textCounterPlaceable?.placeRelative(x = 0, y = 0)
                    } else {
                        animatedCounterPlaceable?.placeRelative(x = 0, y = 0)
                    }
                }
            }
        }
    }
}

@Composable
private fun AnimatedCounter(
    paddedNumber: String,
    onAnimationCompleted: (() -> Unit)? = null,
    parentWidth: Int = 0,
    autoSize: Boolean = false,
    textColor: Color = Loyalty,
) {
    // 13.dp = 2 * 6.dp (padding of the divider) + 1 (the size of the divider)
    val screenWidth = parentWidth.toDp() - (13.dp * (paddedNumber.length - 1))
    val charWidth = screenWidth / paddedNumber.length
    paddedNumber.forEachIndexed { index, digit ->
        val isLast = index == paddedNumber.length - 1
        AnimateNumber(
            number = digit.digitToIntOrNull() ?: 0,
            reversedIndex = paddedNumber.length - index + 1,
            onAnimationCompleted = if (isLast) onAnimationCompleted else null,
            autoSize = autoSize,
            charWidth = charWidth,
            textColor = textColor,
        )
        if (index < paddedNumber.length - 1) {
            AccorDividerVertical(
                modifier = Modifier
                    .height(10.dp)
                    .padding(horizontal = 6.dp),
            )
        }
    }
}

@Composable
private fun InitialCounter(
    paddedNumber: String,
    paddedStartValue: String,
    parentWidth: Int = 0,
    autoSize: Boolean = false,
    textColor: Color = Loyalty,
) {
    val screenWidth = parentWidth.toDp() - (13.dp * (paddedNumber.length - 1))
    val charWidth = screenWidth / paddedNumber.length
    val h1 = AccorTypography.h1.copy(color = textColor)
    var textStyle by remember { mutableStateOf(h1) }
    var readyToDraw by remember { mutableStateOf(false) }

    paddedNumber.forEachIndexed { index, _ ->
        AccorText(
            modifier = Modifier
                .onlyIf(!autoSize) {
                    width(24.dp)
                }
                .onlyIf(autoSize) {
                    requiredWidth(charWidth)
                },
            text = AccorTextValue.String(
                value = paddedStartValue.getOrNull(index)?.toString() ?: "0",
                textAlign = TextAlign.Center,
                onTextLayout = { textLayoutResult ->
                    if (autoSize) {
                        if (textLayoutResult.didOverflowWidth) {
                            textStyle = textStyle.copy(fontSize = textStyle.fontSize * 0.9)
                        } else {
                            readyToDraw = true
                        }
                    }
                }
            ),
            testTagComponent = "number",
            style = AccorTextStyle.Custom(
                textStyle = if (autoSize) textStyle else AccorTypography.h1.copy(color = textColor)
            ),
        )
        if (index < paddedNumber.length - 1 && !autoSize) {
            AccorDividerVertical(
                modifier = Modifier
                    .height(10.dp)
                    .padding(horizontal = 6.dp),
            )
        }
    }
}

@Composable
private fun AnimateNumber(
    number: Int,
    reversedIndex: Int,
    onAnimationCompleted: (() -> Unit)? = null,
    autoSize: Boolean = false,
    charWidth: Dp = 0.dp,
    textColor: Color = Loyalty,
) {
    var count by remember { mutableIntStateOf(0) }
    val textStyleBody1 = TextStyle(
        letterSpacing = 0.25.sp,
        fontSize = 68.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        lineHeight = 40.sp,
        color = textColor,
    )
    var textStyle by remember { mutableStateOf(textStyleBody1) }
    var readyToDraw by remember { mutableStateOf(false) }
    LaunchedEffect(number) {
        delay(DELAY_BEFORE_STARTING * reversedIndex)
        for (i in 0..DECIMAL_NUMBER + number) {
            delay(DISPLAY_TIME)
            count = i % DECIMAL_NUMBER // get only unit number
        }
        onAnimationCompleted?.invoke()
    }
    AnimatedContent(
        targetState = count,
        transitionSpec = {
            (slideInVertically { height -> -height } togetherWith slideOutVertically { height -> height })
                .using(SizeTransform(clip = true))
        },
        label = "casinoAnimation",
    ) { targetCount ->
        AccorText(
            modifier = Modifier
                .onlyIf(!autoSize) {
                    width(24.dp)
                }
                .onlyIf(autoSize) {
                    requiredWidth(charWidth)
                },
            text = AccorTextValue.String(
                value = targetCount.toString(),
                textAlign = TextAlign.Center,
                onTextLayout = { textLayoutResult ->
                    if (autoSize) {
                        if (textLayoutResult.didOverflowWidth) {
                            textStyle = textStyle.copy(fontSize = textStyle.fontSize * 0.9)
                        } else {
                            readyToDraw = true
                        }
                    }
                }
            ),
            testTagComponent = "number",
            style = AccorTextStyle.Custom(
                textStyle = if (autoSize) textStyle else AccorTypography.h1.copy(color = textColor)
            ),
        )
    }
}

private const val MAX_NUMBER_WITH_ANIMATION = 6

@Preview(
    name = "AccorCasino - FR (Light)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    group = "Light",
    locale = "fr",
)
@Composable
private fun AccorCasino1Preview() {
    AccorTheme {
        AccorCasino(number = 1)
    }
}

@Preview(
    name = "AccorCasino - FR (Light)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    group = "Light",
    locale = "fr",
)
@Composable
private fun AccorCasino2Preview() {
    AccorTheme {
        AccorCasino(number = 20)
    }
}

@Preview(
    name = "AccorCasino - FR (Light)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    group = "Light",
    locale = "fr",
)
@Composable
private fun AccorCasino3Preview() {
    AccorTheme {
        AccorCasino(number = 320)
    }
}

@Preview(
    name = "AccorCasino - FR (Light)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    group = "Light",
    locale = "fr",
)
@Composable
private fun AccorCasino4Preview() {
    AccorTheme {
        AccorCasino(number = 4320)
    }
}

@Preview(
    name = "AccorCasino - FR (Light)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    group = "Light",
    locale = "fr",
)
@Composable
private fun AccorCasino5Preview() {
    AccorTheme {
        AccorCasino(number = 54320)
    }
}

@Preview(
    name = "AccorCasino - FR (Light)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    group = "Light",
    locale = "fr",
)
@Composable
private fun AccorCasino6Preview() {
    AccorTheme {
        AccorCasino(number = 654320)
    }
}

@Preview(
    name = "AccorCasino - FR (Light)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    group = "Light",
    locale = "fr",
)
@Composable
private fun AccorCasino7Preview() {
    AccorTheme {
        AccorCasino(number = 7654320)
    }
}

const val MIN_SIZE = 3
const val PAD_CHAR = '0'
const val DELAY_BEFORE_STARTING = 100L
const val DISPLAY_TIME = 125L
const val DECIMAL_NUMBER = 10
