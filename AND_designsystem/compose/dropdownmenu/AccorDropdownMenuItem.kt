package com.accor.designsystem.compose.dropdownmenu

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.accor.Accor

@Composable
fun AccorDropdownMenuItem(
    modifier: Modifier = Modifier,
    text: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    testTagComponent: String,
    onClick: () -> Unit,
) {
    DropdownMenuItem(
        modifier = modifier.accorTestTag(
            type = AccorTestTag.Type.DropDownMenu,
            component = testTagComponent,
        ),
        text = {
            Text(
                modifier = Modifier.accorTestTag(
                    type = AccorTestTag.Type.Text,
                    component = testTagComponent,
                ),
                text = text,
            )
        },
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        colors = MenuDefaults.itemColors(
            textColor = MaterialTheme.colors.onSurface,
            leadingIconColor = MaterialTheme.colors.onSurface,
            trailingIconColor = MaterialTheme.colors.onSurface,
        ),
        contentPadding = PaddingValues(start = 12.dp, end = 16.dp),
        onClick = onClick,
    )
}

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        AccorDropdownMenuItem(
            text = "Text",
            leadingIcon = {
                AccorIcon(
                    imageVector = AccorIcons.Accor,
                    contentDescription = null,
                    testTagComponent = "",
                )
            },
            trailingIcon = null,
            testTagComponent = "",
            onClick = {},
        )
    }
}
