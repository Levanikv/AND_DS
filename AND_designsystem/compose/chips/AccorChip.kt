package com.accor.designsystem.compose.chips

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceHigh
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceMid
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineLow
import com.accor.designsystem.compose.AccorColor.NewColors.OutlinePrimaryLow
import com.accor.designsystem.compose.AccorColor.NewColors.PrimaryContainerHigh
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.AccorTheme

@Composable
fun AccorChip(
    modifier: Modifier = Modifier,
    mode: AccorChipMode,
    text: String,
    icon: ImageVector? = null,
    isEnabled: Boolean = true,
    onClick: () -> Unit,
) {
    AccorChip(
        modifier = modifier,
        mode = mode,
        text = AnnotatedString(text = text),
        icon = icon,
        isEnabled = isEnabled,
        onClick = onClick,
    )
}

@Composable
fun AccorChip(
    modifier: Modifier = Modifier,
    mode: AccorChipMode,
    text: AnnotatedString,
    icon: ImageVector? = null,
    isEnabled: Boolean = true,
    onClick: () -> Unit,
) {
    val chipHorizontalPadding = 8.dp
    val iconSize = 18.dp

    when (mode) {
        is AccorChipMode.Filter -> {
            val textMinWidth = chipMinWidth - if (icon != null) {
                chipHorizontalPadding + iconSize + 8.dp + (chipHorizontalPadding * 2)
            } else {
                (chipHorizontalPadding * 2) + (chipHorizontalPadding * 2)
            }

            FilterChip(
                modifier = modifier,
                label = {
                    Text(
                        modifier = Modifier.defaultMinSize(minWidth = textMinWidth),
                        text = text,
                        fontWeight = if (mode.isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        textAlign = TextAlign.Center,
                    )
                },
                selected = mode.isSelected,
                enabled = isEnabled,
                elevation = null,
                leadingIcon = icon?.let {
                    {
                        Icon(
                            modifier = Modifier.size(iconSize),
                            imageVector = it,
                            contentDescription = null,
                        )
                    }
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = Color.Transparent,
                    selectedContainerColor = PrimaryContainerHigh,
                    disabledContainerColor = PrimaryContainerHigh.copy(alpha = 0.3F),
                    disabledSelectedContainerColor = PrimaryContainerHigh.copy(alpha = 0.6F),
                    labelColor = OnSurfaceHigh,
                    selectedLabelColor = OnSurfaceHigh,
                    disabledLabelColor = OnSurfaceLow.copy(alpha = 0.6F),
                    iconColor = OnSurfaceHigh,
                    selectedLeadingIconColor = OnSurfaceHigh,
                    disabledLeadingIconColor = OnSurfaceLow.copy(alpha = 0.6F),
                    selectedTrailingIconColor = OnSurfaceMid,
                    disabledTrailingIconColor = OnSurfaceMid.copy(alpha = 0.4F),
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = isEnabled,
                    selected = mode.isSelected,
                    borderColor = OutlineLow,
                    selectedBorderColor = OutlinePrimaryLow,
                    disabledSelectedBorderColor = OutlinePrimaryLow.copy(alpha = 0.6F),
                ),
                onClick = onClick,
            )
        }

        is AccorChipMode.Input -> {
            val textMinWidth = chipMinWidth - if (icon != null) {
                chipHorizontalPadding + iconSize + 8.dp + 8.dp + iconSize + chipHorizontalPadding
            } else {
                (chipHorizontalPadding / 2) + chipHorizontalPadding + 8.dp + iconSize + chipHorizontalPadding
            }

            InputChip(
                modifier = modifier,
                label = {
                    Text(
                        modifier = Modifier.defaultMinSize(minWidth = textMinWidth),
                        text = text,
                        textAlign = TextAlign.Center,
                    )
                },
                selected = true,
                enabled = isEnabled,
                elevation = null,
                leadingIcon = icon?.let {
                    {
                        Icon(
                            modifier = Modifier.size(iconSize),
                            imageVector = it,
                            contentDescription = null,
                        )
                    }
                },
                trailingIcon = {
                    Icon(
                        modifier = Modifier.size(iconSize),
                        imageVector = Icons.Filled.Clear,
                        contentDescription = null,
                    )
                },
                colors = InputChipDefaults.inputChipColors(
                    selectedContainerColor = Color.Transparent,
                    disabledSelectedContainerColor = SurfaceContainerMid.copy(alpha = 0.3F),
                    selectedLabelColor = OnSurfaceHigh,
                    disabledLabelColor = OnSurfaceLow.copy(alpha = 0.6F),
                    selectedLeadingIconColor = OnSurfaceHigh,
                    disabledLeadingIconColor = OnSurfaceLow.copy(alpha = 0.6F),
                    selectedTrailingIconColor = OnSurfaceMid,
                    disabledTrailingIconColor = OnSurfaceMid.copy(alpha = 0.4F),
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = isEnabled,
                    selected = true,
                    borderColor = OutlineLow,
                    selectedBorderColor = OutlineLow,
                    selectedBorderWidth = 1.dp,
                    disabledSelectedBorderColor = OutlineLow,
                ),
                onClick = onClick,
            )
        }
    }
}

sealed interface AccorChipMode {

    data class Filter(
        val isSelected: Boolean,
    ) : AccorChipMode

    data object Input : AccorChipMode
}

private val chipMinWidth = 80.dp

@Preview(
    name = "FilterChip - Light",
    group = "Light",
    locale = "fr",
    fontScale = 1f,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    device = Devices.TABLET,
)
@Preview(
    name = "FilterChip - Dark",
    group = "Dark",
    locale = "fr",
    fontScale = 1f,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    device = Devices.TABLET,
)
@Composable
private fun FilterChipPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AccorChip(
                    mode = AccorChipMode.Filter(isSelected = false),
                    text = "Without icon - unselected",
                    onClick = {},
                )
                AccorChip(
                    mode = AccorChipMode.Filter(isSelected = false),
                    text = "Without icon - unselected disabled",
                    isEnabled = false,
                    onClick = {},
                )
                AccorChip(
                    mode = AccorChipMode.Filter(isSelected = true),
                    text = "Without icon - selected",
                    onClick = {},
                )
                AccorChip(
                    mode = AccorChipMode.Filter(isSelected = true),
                    text = "Without icon - selected disabled",
                    isEnabled = false,
                    onClick = {},
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AccorChip(
                    mode = AccorChipMode.Filter(isSelected = false),
                    text = "With icon - unselected",
                    icon = Icons.Filled.Image,
                    onClick = {},
                )
                AccorChip(
                    mode = AccorChipMode.Filter(isSelected = false),
                    text = "With icon - unselected disabled",
                    icon = Icons.Filled.Image,
                    isEnabled = false,
                    onClick = {},
                )
                AccorChip(
                    mode = AccorChipMode.Filter(isSelected = true),
                    text = "With icon - selected",
                    icon = Icons.Filled.Image,
                    onClick = {},
                )
                AccorChip(
                    mode = AccorChipMode.Filter(isSelected = true),
                    text = "With icon - selected disabled",
                    icon = Icons.Filled.Image,
                    isEnabled = false,
                    onClick = {},
                )
            }
        }
    }
}

@Preview(
    name = "InputChip - Light",
    group = "Light",
    locale = "fr",
    fontScale = 1f,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    device = Devices.TABLET,
)
@Preview(
    name = "InputChip - Dark",
    group = "Dark",
    locale = "fr",
    fontScale = 1f,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    device = Devices.TABLET,
)
@Composable
private fun InputChipPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AccorChip(
                    mode = AccorChipMode.Input,
                    text = "Without icon",
                    onClick = {},
                )
                AccorChip(
                    mode = AccorChipMode.Input,
                    text = "Without icon - disabled",
                    isEnabled = false,
                    onClick = {},
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AccorChip(
                    mode = AccorChipMode.Input,
                    text = "With icon",
                    icon = Icons.Filled.Image,
                    onClick = {},
                )
                AccorChip(
                    mode = AccorChipMode.Input,
                    text = "With icon - disabled",
                    icon = Icons.Filled.Image,
                    isEnabled = false,
                    onClick = {},
                )
            }
        }
    }
}
