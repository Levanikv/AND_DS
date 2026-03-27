package com.accor.designsystem.compose.listlabel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.Calendar

@Composable
fun AccorListLabelExpanded(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue,
    primaryImage: AccorListLabelImage? = null,
    isLoading: Boolean = false,
    testTagComponent: String,
    content: @Composable () -> Unit,
) {
    Column(modifier = modifier.accorFillMaxWidth()) {
        AccorListLabel(
            primaryText = primaryText,
            primaryImage = primaryImage,
            testTagComponent = testTagComponent,
            hasPlaceholder = isLoading,
        )
        content()
    }
}

@AccorPreviews
@Composable
private fun AccorListLabelExpandedPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelExpanded(
                primaryText = AccorTextValue.String("Test"),
                primaryImage = AccorListLabelImage.AccorListLabelPrimaryIcon(
                    icon = AccorIcons.Calendar,
                ),
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(start = 24.dp),
                    text = AccorTextValue.String("Color Custom"),
                    style = AccorTextStyle.Custom(TextStyle(AccorColor.NewColors.Gold)),
                    testTagComponent = "",
                )
            }
            AccorListLabelExpanded(
                primaryText = AccorTextValue.String("Test"),
                testTagComponent = "",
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
