@file:Suppress("LongParameterList")

package com.accor.designsystem.integerselector

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineMid
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility

/**
 * To use with [accorSteppableSemantics]
 */
@Composable
fun AccorStepper(
    modifier: Modifier = Modifier,
    value: Int,
    valueRange: ClosedRange<Int>,
    isEnabled: Boolean = true,
    stepBy: Int = 1,
    onValueChange: (value: Int) -> Unit,
    testTagComponent: String,
    valueContent: @Composable RowScope.() -> Unit = {
        AccorText(
            modifier = Modifier
                .defaultMinSize(minWidth = 48.dp),
            text = AccorTextValue.String(value = value.toString(), textAlign = TextAlign.Center),
            style = AccorTextStyle.Subtitle,
            testTagComponent = testTagComponent,
        )
    },
) {
    Row(
        modifier = modifier
            .accorHideFromAccessibility(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RemoveCta(
            onValueChange = onValueChange,
            currentValue = value,
            minValue = valueRange.start,
            stepBy = stepBy,
            isEnabled = isEnabled,
            testTagComponent = testTagComponent,
        )
        valueContent()
        AddCta(
            onValueChange = onValueChange,
            currentValue = value,
            maxValue = valueRange.endInclusive,
            stepBy = stepBy,
            isEnabled = isEnabled,
            testTagComponent = testTagComponent,
        )
    }
}

@Composable
private fun AddCta(
    modifier: Modifier = Modifier,
    onValueChange: (Int) -> Unit,
    currentValue: Int,
    maxValue: Int,
    stepBy: Int,
    isEnabled: Boolean,
    testTagComponent: String,
) {
    val newValue = currentValue + stepBy
    Cta(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Button, component = "${testTagComponent}Add"),
        mode = AccorStepperMode.PLUS,
        newValue = newValue,
        isEnabled = isEnabled && (newValue <= maxValue),
        onValueChange = onValueChange,
    )
}

@Composable
private fun RemoveCta(
    modifier: Modifier = Modifier,
    onValueChange: (Int) -> Unit,
    currentValue: Int,
    minValue: Int,
    stepBy: Int,
    isEnabled: Boolean,
    testTagComponent: String,
) {
    val newValue = currentValue - stepBy
    Cta(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Button, component = "${testTagComponent}Remove"),
        mode = AccorStepperMode.MINUS,
        newValue = newValue,
        isEnabled = isEnabled && (newValue >= minValue),
        onValueChange = onValueChange,
    )
}

@Composable
private fun Cta(
    modifier: Modifier = Modifier,
    mode: AccorStepperMode,
    newValue: Int,
    isEnabled: Boolean,
    onValueChange: (Int) -> Unit,
) {
    val color by animateColorAsState(targetValue = if (isEnabled) Primary else OutlineMid)
    Canvas(
        modifier = modifier
            .size(32.dp)
            .clip(AccorShapes.small)
            .border(width = 1.dp, shape = AccorShapes.small, color = color)
            .clickable(enabled = isEnabled) {
                onValueChange(newValue)
            }
    ) {
        drawRect(
            color = color,
            topLeft = Offset(
                x = size.width.div(2).minus(SYMBOL_SIZE / 2F),
                y = size.height.div(2).minus(SYMBOL_THICKNESS / 2F),
            ),
            size = Size(width = SYMBOL_SIZE, height = SYMBOL_THICKNESS),
        )

        if (mode == AccorStepperMode.PLUS) {
            drawRect(
                color = color,
                topLeft = Offset(
                    x = size.width.div(2).minus(SYMBOL_THICKNESS / 2F),
                    y = size.height.div(2).minus(SYMBOL_SIZE / 2F),
                ),
                size = Size(width = SYMBOL_THICKNESS, height = SYMBOL_SIZE),
            )
        }
    }
}

private enum class AccorStepperMode {

    MINUS,
    PLUS,
}

private const val SYMBOL_SIZE: Float = 30F
private const val SYMBOL_THICKNESS: Float = 6F

@AccorPreviews
@Composable
private fun AccorStepperSimpleValuePreview() {
    AccorTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colors.background),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorStepper(
                value = 0,
                valueRange = 0..52,
                onValueChange = {},
                testTagComponent = "",
            )
            AccorStepper(
                value = 1,
                valueRange = 0..52,
                onValueChange = {},
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun AccorStepperCustomValuePreview() {
    AccorTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colors.background),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorStepper(
                value = 1,
                valueRange = 0..6,
                stepBy = 1,
                onValueChange = {},
                testTagComponent = "",
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    AccorText(
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp),
                        text = AccorTextValue.String(value = "20 € d’économie", textAlign = TextAlign.Center),
                        style = AccorTextStyle.Subtitle,
                        testTagComponent = "",
                    )
                    AccorText(
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp),
                        text = AccorTextValue.String(value = "1000 points Reward", textAlign = TextAlign.Center),
                        style = AccorTextStyle.Subtitle,
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}
