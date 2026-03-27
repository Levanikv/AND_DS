package com.accor.designsystem.compose.listlabel

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.listlabel.AccorListLabelImage.AccorListLabelPrimaryIcon
import com.accor.designsystem.compose.modifier.clickable.accorClickable
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.Calendar

@Suppress("LongMethod", "LongParameterList")
@Composable
fun AccorListLabelExpandable(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue? = null,
    primaryTextStyle: AccorTextStyle = AccorTextStyle.Subtitle,
    primaryImage: AccorListLabelImage? = null,
    secondaryText: AccorTextValue? = null,
    secondaryTextStyle: AccorTextStyle = AccorTextStyle.Body2Strong(),
    secondaryIcon: ImageVector? = null,
    secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW,
    expanded: Boolean,
    onExpansionChanged: (Boolean) -> Unit,
    testTagComponent: String,
    isLoading: Boolean = false,
    content: @Composable () -> Unit,
) {
    val arrowRotationAnim by animateFloatAsState(
        targetValue = if (expanded) -EXPANDABLE_ARROW_ROTATION else EXPANDABLE_ARROW_ROTATION,
    )
    Column(modifier = modifier.accorFillMaxWidth()) {
        Row(
            modifier = Modifier
                .accorFillMaxWidth()
                .accorClickable(enabled = !isLoading) { onExpansionChanged(!expanded) },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AccorListLabel(
                modifier = Modifier.weight(weight = 1.0f),
                primaryText = primaryText,
                primaryTextStyle = primaryTextStyle,
                primaryImage = primaryImage,
                secondaryText = secondaryText,
                secondaryTextStyle = secondaryTextStyle,
                secondaryIcon = secondaryIcon,
                secondaryIconColor = secondaryIconColor,
                testTagComponent = COMPONENT_TEST_TAG,
                hasPlaceholder = isLoading,
            )
            if (!isLoading) {
                Spacer(modifier = Modifier.width(8.dp))
                AccorIcon(
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(arrowRotationAnim)
                        .semantics { this.role = Role.Button },
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = null,
                    tint = OnSurfaceLow.copy(alpha = DefaultAlpha),
                    testTagComponent = testTagComponent,
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
        }
        AnimatedVisibility(visible = expanded) {
            content()
        }
    }
}

@Suppress("LongMethod")
@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelExpandable(
                primaryText = AccorTextValue.String("Test"),
                primaryImage = AccorListLabelPrimaryIcon(
                    icon = AccorIcons.Calendar,
                ),
                testTagComponent = "",
                expanded = false,
                onExpansionChanged = {},
            ) {
                AccorText(
                    modifier = Modifier.padding(start = 24.dp),
                    text = AccorTextValue.String("Color Custom"),
                    style = AccorTextStyle.Custom(TextStyle(AccorColor.NewColors.Gold)),
                    testTagComponent = "",
                )
            }
            AccorListLabelExpandable(
                primaryText = AccorTextValue.String("Test"),
                testTagComponent = "",
                expanded = true,
                onExpansionChanged = {},
            ) {
                AccorText(
                    modifier = Modifier.padding(start = 24.dp),
                    text = AccorTextValue.String("Color Custom"),
                    style = AccorTextStyle.Custom(TextStyle(AccorColor.NewColors.Gold)),
                    testTagComponent = "",
                )
            }
            AccorListLabelExpandable(
                primaryText = AccorTextValue.String("Test"),
                testTagComponent = "",
                expanded = false,
                onExpansionChanged = {},
            ) {
                AccorText(
                    modifier = Modifier.padding(start = 24.dp),
                    text = AccorTextValue.String("Color Custom"),
                    style = AccorTextStyle.Custom(TextStyle(AccorColor.NewColors.Gold)),
                    testTagComponent = "",
                )
            }
            AccorListLabelExpandable(
                primaryText = AccorTextValue.String("Test"),
                testTagComponent = "",
                expanded = true,
                onExpansionChanged = {},
            ) {
                AccorText(
                    modifier = Modifier.padding(start = 24.dp),
                    text = AccorTextValue.String("Color Custom"),
                    style = AccorTextStyle.Custom(TextStyle(AccorColor.NewColors.Gold)),
                    testTagComponent = "",
                )
            }
            AccorListLabelExpandable(
                primaryText = AccorTextValue.String("Test"),
                testTagComponent = "",
                expanded = false,
                onExpansionChanged = {},
            ) {
                AccorText(
                    modifier = Modifier.padding(start = 24.dp),
                    text = AccorTextValue.String("Color Custom"),
                    style = AccorTextStyle.Custom(TextStyle(AccorColor.NewColors.Gold)),
                    testTagComponent = "",
                )
            }
        }
    }
}

private const val EXPANDABLE_ARROW_ROTATION = 90F
private const val COMPONENT_TEST_TAG = "expandableListLabel"
