package com.accor.designsystem.compose.slider

import androidx.annotation.IntRange
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.preview.ThemePreviews

@Suppress("UNCHECKED_CAST", "CyclomaticComplexMethod")
@Composable
fun <T : Comparable<T>> AccorRangeSlider(
    modifier: Modifier = Modifier,
    value: ClosedFloatingPointRange<T>,
    valueRange: ClosedRange<T>,
    onValueChange: (value: ClosedFloatingPointRange<T>) -> Unit,
    onValueChangeFinished: (() -> Unit)? = null,
    @IntRange(from = 0)
    steps: Int = 0,
    testTagComponent: String,
) {
    val floatValue = when (value.start) {
        is Float -> (value.start as Float)..(value.endInclusive as Float)
        is Double -> (value.start as Double).toFloat()..(value.endInclusive as Double).toFloat()
        is Int -> (value.start as Double).toFloat()..(value.endInclusive as Double).toFloat()
        else -> error("value must be either Float, Double or Int")
    }
    val floatValueRange = (when (value.start) {
        is Float -> valueRange.start as Float
        is Double -> (valueRange.start as Double).toFloat()
        is Int -> (valueRange.start as Int).toFloat()
        else -> error("value must be either Float, Double or Int")
    })..when (value.start) {
        is Float -> valueRange.endInclusive as Float
        is Double -> (valueRange.endInclusive as Double).toFloat()
        is Int -> (valueRange.endInclusive as Int).toFloat()
        else -> error("value must be either Float, Double or Int")
    }
    val colors = SliderDefaults.colors(
        activeTrackColor = getColor(AccorColor.NewColors.Primary, AccorColor.NewColors.LoyaltyContainerHigh),
        inactiveTrackColor = getColor(AccorColor.NewColors.OutlineMid, AccorColor.NewColors.OnSurfaceLow),
        activeTickColor = getColor(light = OnInverse, dark = OnLoyaltyContainerLow),
        inactiveTickColor = getColor(light = OnInverse, dark = OnLoyaltyContainerLow),
        thumbColor = getColor(AccorColor.NewColors.Primary, AccorColor.NewColors.Primary),
    )

    Column(modifier = modifier) {
        RangeSlider(
            modifier = Modifier
                .semantics { stateDescription = value.toString() }
                .accorTestTag(type = AccorTestTag.Type.Slider, component = testTagComponent),
            value = floatValue,
            valueRange = floatValueRange,
            onValueChange = {
                onValueChange(
                    when (value.start) {
                        is Float -> it as ClosedFloatingPointRange<T>
                        is Double -> (it.start.toDouble()..it.endInclusive.toDouble()) as ClosedFloatingPointRange<T>
                        is Int -> (it.start.toInt()..it.endInclusive.toInt()) as ClosedFloatingPointRange<T>
                        else -> error("value must be either Float, Double or Int")
                    }
                )
            },
            onValueChangeFinished = onValueChangeFinished,
            colors = colors,
            steps = steps,
        )
    }
}

@ThemePreviews
@Composable
private fun Preview() {
    AccorTheme {
        var value by remember { mutableStateOf(3F..5F) }

        Box(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorRangeSlider(
                value = value,
                valueRange = 0F..8F,
                onValueChange = { value = it },
                testTagComponent = "rating",
            )
        }
    }
}

@ThemePreviews
@Composable
private fun PreviewWithSteps() {
    AccorTheme {
        var value by remember { mutableStateOf(3F..5F) }

        Box(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorRangeSlider(
                value = value,
                valueRange = 0F..8F,
                onValueChange = { value = it },
                steps = 3,
                testTagComponent = "rating",
            )
        }
    }
}
