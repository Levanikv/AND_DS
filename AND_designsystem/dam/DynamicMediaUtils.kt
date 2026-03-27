package com.accor.designsystem.dam

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import com.accor.designsystem.compose.utils.roundToPx
import com.accor.designsystem.compose.utils.toPx

@Composable
fun dynamicMediaConfigurationFromSize(
    height: Dp,
    width: Dp,
): DynamicMedia.Configuration {
    val actualRatio = width.toPx() / height.toPx()
    var damSmartCrop: DynamicMedia.SmartCrop? = null
    var distanceToSmartCropRatio: Float? = null

    DynamicMedia.SmartCrop.entries.forEach { currentRatio ->
        val currentDistance = kotlin.math.abs(actualRatio - currentRatio.ratioValue)
        if (currentDistance < (distanceToSmartCropRatio ?: Float.MAX_VALUE)) {
            damSmartCrop = currentRatio
            distanceToSmartCropRatio = currentDistance
        }
    }

    return DynamicMedia.Configuration(
        smartCrop = damSmartCrop,
        height = height.roundToPx(),
        width = width.roundToPx(),
    )
}
