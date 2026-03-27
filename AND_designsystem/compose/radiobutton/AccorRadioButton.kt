package com.accor.designsystem.compose.radiobutton

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.LocalContentColor
import androidx.compose.material.LocalRippleConfiguration
import androidx.compose.material.MaterialTheme
import androidx.compose.material.RippleConfiguration
import androidx.compose.material.RippleDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineMid
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorRadioButton(
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    isSelected: Boolean,
    onClick: (() -> Unit)?,
    testTagComponent: String,
) {
    CompositionLocalProvider(
        LocalRippleConfiguration provides RippleConfiguration(
            color = if (isSelected) Primary else getColor(light = OnSurfaceLow, dark = OutlineMid),
            rippleAlpha = RippleDefaults.rippleAlpha(
                contentColor = LocalContentColor.current,
                lightTheme = MaterialTheme.colors.isLight,
            ),
        ),
    ) {
        RadioButton(
            modifier = modifier.accorTestTag(type = AccorTestTag.Type.Checkbox, component = testTagComponent),
            enabled = isEnabled,
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = Primary,
                unselectedColor = getColor(light = OnSurfaceLow, dark = OutlineMid),
                disabledSelectedColor = getColor(
                    light = OnSurfaceLow,
                    dark = OutlineMid,
                ).copy(alpha = 0.38F),
                disabledUnselectedColor = getColor(
                    light = OnSurfaceLow,
                    dark = OutlineMid,
                ).copy(alpha = 0.38F),
            ),
        )
    }
}

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            Row {
                AccorRadioButton(
                    isEnabled = true,
                    isSelected = true,
                    onClick = {},
                    testTagComponent = "",
                )
                AccorRadioButton(
                    isEnabled = false,
                    isSelected = true,
                    onClick = {},
                    testTagComponent = "",
                )
            }
            Row {
                AccorRadioButton(
                    isEnabled = true,
                    isSelected = false,
                    onClick = {},
                    testTagComponent = "",
                )
                AccorRadioButton(
                    isEnabled = false,
                    isSelected = false,
                    onClick = {},
                    testTagComponent = "",
                )
            }
        }
    }
}
