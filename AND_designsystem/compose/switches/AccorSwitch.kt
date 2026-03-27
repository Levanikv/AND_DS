package com.accor.designsystem.compose.switches

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.LocalContentColor
import androidx.compose.material.LocalRippleConfiguration
import androidx.compose.material.MaterialTheme
import androidx.compose.material.RippleConfiguration
import androidx.compose.material.RippleDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import com.accor.designsystem.compose.AccorColor.NewColors.OnPrimary
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceMid
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineHigh
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineLow
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineMid
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorSwitch(
    modifier: Modifier = Modifier,
    isChecked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    isEnabled: Boolean = true,
    testTagComponent: String,
) {
    CompositionLocalProvider(
        LocalRippleConfiguration provides RippleConfiguration(
            color = if (isChecked) Primary else OnSurfaceMid,
            rippleAlpha = RippleDefaults.rippleAlpha(
                contentColor = LocalContentColor.current,
                lightTheme = MaterialTheme.colors.isLight,
            ),
        ),
    ) {
        Switch(
            modifier = modifier.accorTestTag(type = AccorTestTag.Type.Switch, component = testTagComponent),
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            enabled = isEnabled,
            colors = SwitchDefaults.colors(
                checkedTrackColor = Primary,
                checkedThumbColor = OnPrimary,
                uncheckedTrackColor = OutlineLow,
                uncheckedThumbColor = OnSurfaceMid,
                uncheckedBorderColor = getColor(light = OnSurfaceLow, dark = OutlineMid),
                disabledCheckedTrackColor = Primary.copy(alpha = 0.24F),
                disabledCheckedThumbColor = OnPrimary,
                disabledUncheckedTrackColor = getColor(light = OutlineMid, dark = OutlineHigh).copy(alpha = 0.24F),
                disabledUncheckedThumbColor = OnSurfaceMid.copy(alpha = 0.24F),
                disabledUncheckedBorderColor = getColor(
                    light = OnSurfaceLow,
                    dark = OutlineMid,
                ).copy(alpha = 0.24F),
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
                AccorSwitch(
                    isChecked = true,
                    onCheckedChange = {},
                    isEnabled = true,
                    testTagComponent = "",
                )
                AccorSwitch(
                    isChecked = true,
                    onCheckedChange = {},
                    isEnabled = false,
                    testTagComponent = "",
                )
            }
            Row {
                AccorSwitch(
                    isChecked = false,
                    onCheckedChange = {},
                    isEnabled = true,
                    testTagComponent = "",
                )
                AccorSwitch(
                    isChecked = false,
                    onCheckedChange = {},
                    isEnabled = false,
                    testTagComponent = "",
                )
            }
        }
    }
}
