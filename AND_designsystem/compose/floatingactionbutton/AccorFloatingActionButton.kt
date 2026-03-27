package com.accor.designsystem.compose.floatingactionbutton

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
fun AccorFloatingActionButton(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    testTagComponent: String,
    onClick: () -> Unit,
) {
    val onSafeClick = remember { OnSafeClick() }

    FloatingActionButton(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Button, component = testTagComponent),
        containerColor = Primary,
        contentColor = OnPrimary,
        onClick = { onSafeClick.onClick(onClick) },
    ) {
        Icon(imageVector = icon, contentDescription = null)
    }
}

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        AccorFloatingActionButton(
            icon = Icons.Filled.Add,
            testTagComponent = "",
            onClick = {},
        )
    }
}
