package com.accor.designsystem.compose.slider

import androidx.annotation.IntRange
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor.NewColors.LoyaltyContainerHigh
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnSecondaryContainer
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineMid
import com.accor.designsystem.compose.AccorColor.NewColors.OverlayHigh
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorColor.NewColors.PrimaryContainerHigh
import com.accor.designsystem.compose.AccorColor.NewColors.Surface
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.preview.ThemePreviews
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlin.math.roundToInt

@Suppress("UNCHECKED_CAST", "CyclomaticComplexMethod")
@Composable
fun <T : Comparable<T>> AccorSlider(
    modifier: Modifier = Modifier,
    value: T,
    valueRange: ClosedRange<T>,
    onValueChange: (value: T) -> Unit,
    onValueChangeFinished: (() -> Unit)? = null,
    @IntRange(from = 0)
    steps: Int = 0,
    stepLabels: ImmutableList<String> = persistentListOf(),
    stepContentDescriptions: ImmutableList<String> = stepLabels,
    isReversed: Boolean = false,
    colorMode: AccorSliderColorMode,
    testTagComponent: String,
) {
    val floatValue = when (value) {
        is Float -> value
        is Double -> value.toFloat()
        is Int -> value.toFloat()
        is Long -> value.toFloat()
        is Dp -> value.value
        else -> error("value must be either Float, Double, Int, Long or Dp")
    }
    val floatValueRange = (when (value) {
        is Float -> valueRange.start as Float
        is Double -> (valueRange.start as Double).toFloat()
        is Int -> (valueRange.start as Int).toFloat()
        is Long -> (valueRange.start as Long).toFloat()
        is Dp -> (valueRange.start as Dp).value
        else -> error("value must be either Float, Double, Int, Long or Dp")
    })..when (value) {
        is Float -> valueRange.endInclusive as Float
        is Double -> (valueRange.endInclusive as Double).toFloat()
        is Int -> (valueRange.endInclusive as Int).toFloat()
        is Long -> (valueRange.endInclusive as Long).toFloat()
        is Dp -> (valueRange.endInclusive as Dp).value
        else -> error("value must be either Float, Double, Int, Long or Dp")
    }
    val interactionSource = remember { MutableInteractionSource() }
    val activeTrackColor = colorMode.getActiveTrackColor()
    val inactiveTrackColor = colorMode.getInactiveTrackColor()
    val tickColor = colorMode.getTickColor()
    val thumbColor = colorMode.getThumbColor()
    val colors = SliderDefaults.colors(
        activeTrackColor = if (isReversed) inactiveTrackColor else activeTrackColor,
        inactiveTrackColor = if (isReversed) activeTrackColor else inactiveTrackColor,
        activeTickColor = tickColor,
        inactiveTickColor = tickColor,
        thumbColor = thumbColor,
    )
    val currentStep = calcFraction(
        floatValueRange.start,
        floatValueRange.endInclusive,
        floatValue.coerceIn(floatValueRange.start, floatValueRange.endInclusive),
    ).times(steps + 1).roundToInt()
    val shouldShowStepLabels = steps > 0 && stepLabels.size == (steps + 2)

    Column(modifier = modifier) {
        Slider(
            modifier = Modifier
                .semantics {
                    stateDescription = if (shouldShowStepLabels && stepLabels.size == stepContentDescriptions.size) {
                        stepContentDescriptions.getOrNull(currentStep) ?: value.toString()
                    } else {
                        value.toString()
                    }
                }
                .accorTestTag(type = AccorTestTag.Type.Slider, component = testTagComponent),
            value = floatValue,
            valueRange = floatValueRange,
            onValueChange = {
                onValueChange(
                    when (value) {
                        is Float -> it as T
                        is Double -> it.toDouble() as T
                        is Int -> it.toInt() as T
                        is Long -> it.toLong() as T
                        is Dp -> it.dp as T
                        else -> error("value must be either Float, Double, Int, Long or Dp")
                    },
                )
            },
            onValueChangeFinished = onValueChangeFinished,
            colors = colors,
            steps = steps,
            interactionSource = interactionSource,
        )
        if (shouldShowStepLabels) {
            Row(
                modifier = Modifier
                    .accorHideFromAccessibility()
                    .accorFillMaxWidth()
                    .padding(horizontal = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                stepLabels.forEachIndexed { index, valueLabel ->
                    Box(contentAlignment = Alignment.Center) {
                        // This text is only used so that each valueLabel has the same width
                        AccorText(
                            modifier = Modifier.alpha(0F),
                            text = AccorTextValue.String(
                                value = stepLabels.maxBy { it.length },
                                textAlign = TextAlign.Center,
                            ),
                            style = AccorTextStyle.CaptionStrong(),
                            testTagComponent = "",
                        )
                        AccorText(
                            text = AccorTextValue.String(
                                value = valueLabel,
                                textAlign = TextAlign.Center,
                            ),
                            style = if (index == currentStep) AccorTextStyle.CaptionStrong(AccorTextColor.OnSurfaceMid)
                            else AccorTextStyle.Caption(AccorTextColor.OnSurfaceMid),
                            testTagComponent = "${testTagComponent}ValueLabel",
                        )
                    }
                }
            }
        }
    }
}

// Calculate the 0..1 fraction that `pos` value represents between `a` and `b`
private fun calcFraction(a: Float, b: Float, pos: Float) =
    (if (b - a == 0f) 0f else (pos - a) / (b - a)).coerceIn(0f, 1f)

enum class AccorSliderColorMode {

    LOYALTY,
    ON_IMAGE,
    ;

    @Composable
    fun getActiveTrackColor(): Color = when (this) {
        LOYALTY -> getColor(Primary, LoyaltyContainerHigh)
        ON_IMAGE -> getColor(Surface, OnLoyaltyContainerLow)
    }

    @Composable
    fun getInactiveTrackColor(): Color = when (this) {
        LOYALTY -> getColor(OutlineMid, OnSurfaceLow)
        ON_IMAGE -> OverlayHigh
    }

    @Composable
    fun getTickColor(): Color = when (this) {
        LOYALTY -> getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
        ON_IMAGE -> getColor(light = OnSecondaryContainer, dark = PrimaryContainerHigh)
    }

    @Composable
    fun getThumbColor(): Color = when (this) {
        LOYALTY -> getColor(Primary, Primary)
        ON_IMAGE -> getColor(Surface, OnLoyaltyContainerLow)
    }
}

@ThemePreviews
@Composable
private fun Preview() {
    AccorTheme {
        var value by remember { mutableFloatStateOf(3F) }

        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorSlider(
                value = value,
                valueRange = 0F..4F,
                onValueChange = { value = it },
                isReversed = false,
                colorMode = AccorSliderColorMode.LOYALTY,
                testTagComponent = "rating",
            )
            AccorSlider(
                value = value,
                valueRange = 0F..4F,
                onValueChange = { value = it },
                isReversed = true,
                colorMode = AccorSliderColorMode.LOYALTY,
                testTagComponent = "rating",
            )
        }
    }
}

@ThemePreviews
@Composable
private fun PreviewWithSteps() {
    AccorTheme {
        val stepLabels = persistentListOf("0", "3,0", "3,5", "4,0", "4,5")
        val stepContentDescriptions = persistentListOf("0 sur 5", "3 sur 5", "3,5 sur 5", "4 sur 5", "4,5 sur 5")
        var value by remember { mutableFloatStateOf(3F) }

        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorSlider(
                value = value,
                valueRange = 0F..4F,
                onValueChange = { value = it },
                steps = 3,
                stepLabels = stepLabels,
                stepContentDescriptions = stepContentDescriptions,
                isReversed = false,
                colorMode = AccorSliderColorMode.LOYALTY,
                testTagComponent = "rating",
            )
            AccorSlider(
                value = value,
                valueRange = 0F..4F,
                onValueChange = { value = it },
                steps = 3,
                stepLabels = stepLabels,
                stepContentDescriptions = stepContentDescriptions,
                isReversed = true,
                colorMode = AccorSliderColorMode.LOYALTY,
                testTagComponent = "rating",
            )
        }
    }
}
