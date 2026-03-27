package com.accor.designsystem.compose.checkbox

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.LocalContentColor
import androidx.compose.material.LocalRippleConfiguration
import androidx.compose.material.MaterialTheme
import androidx.compose.material.RippleConfiguration
import androidx.compose.material.RippleDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import com.accor.designsystem.compose.AccorColor.NewColors.OnPrimary
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineMid
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorCheckbox(
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    isChecked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    testTagComponent: String,
) {
    CompositionLocalProvider(
        LocalRippleConfiguration provides RippleConfiguration(
            color = if (isChecked) Primary else getColor(light = OnSurfaceLow, dark = OutlineMid),
            rippleAlpha = RippleDefaults.rippleAlpha(
                contentColor = LocalContentColor.current,
                lightTheme = MaterialTheme.colors.isLight,
            ),
        ),
    ) {
        Checkbox(
            modifier = modifier.accorTestTag(type = AccorTestTag.Type.Checkbox, component = testTagComponent),
            enabled = isEnabled,
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Primary,
                uncheckedColor = getColor(light = OnSurfaceLow, dark = OutlineMid),
                checkmarkColor = OnPrimary,
                disabledCheckedColor = getColor(
                    light = OnSurfaceLow,
                    dark = OutlineMid,
                ).copy(alpha = 0.38F),
                disabledUncheckedColor = getColor(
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
                AccorCheckbox(
                    isEnabled = true,
                    isChecked = true,
                    onCheckedChange = {},
                    testTagComponent = "",
                )
                AccorCheckbox(
                    isEnabled = false,
                    isChecked = true,
                    onCheckedChange = {},
                    testTagComponent = "",
                )
            }
            Row {
                AccorCheckbox(
                    isEnabled = true,
                    isChecked = false,
                    onCheckedChange = {},
                    testTagComponent = "",
                )
                AccorCheckbox(
                    isEnabled = false,
                    isChecked = false,
                    onCheckedChange = {},
                    testTagComponent = "",
                )
            }
        }
    }
}
