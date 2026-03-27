package com.accor.designsystem.compose.floatingactionbutton

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.accor.designsystem.compose.AccorColor.NewColors.OnPrimary
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.OnSafeClick
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorExtendedFloatingActionButton(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    text: String,
    isExtended: Boolean,
    testTagComponent: String,
    onClick: () -> Unit,
) {
    val onSafeClick = remember { OnSafeClick() }

    ExtendedFloatingActionButton(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Button, component = testTagComponent),
        text = { Text(text = text) },
        icon = { Icon(imageVector = icon, contentDescription = null) },
        expanded = isExtended,
        containerColor = Primary,
        contentColor = OnPrimary,
        onClick = { onSafeClick.onClick(onClick) },
    )
}

@AccorPreviews
@Composable
private fun ExtendedPreview() {
    AccorTheme {
        var isExtended by remember { mutableStateOf(true) }

        AccorExtendedFloatingActionButton(
            icon = Icons.Filled.Add,
            text = "Add",
            isExtended = isExtended,
            testTagComponent = "",
            onClick = { isExtended = !isExtended },
        )
    }
}

@AccorPreviews
@Composable
private fun CollapsedPreview() {
    AccorTheme {
        var isExtended by remember { mutableStateOf(false) }

        AccorExtendedFloatingActionButton(
            icon = Icons.Filled.Add,
            text = "Add",
            isExtended = isExtended,
            testTagComponent = "",
            onClick = { isExtended = !isExtended },
        )
    }
}
