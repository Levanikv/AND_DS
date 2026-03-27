package com.accor.designsystem.compose.dropdownmenu

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.iconbutton.AccorIconButton
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.preview.ThemePreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.accor.Accor

@Composable
fun AccorDropdownMenu(
    modifier: Modifier = Modifier,
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    offset: DpOffset = DpOffset(0.dp, 0.dp),
    scrollState: ScrollState = rememberScrollState(),
    properties: PopupProperties = PopupProperties(focusable = true),
    content: @Composable ColumnScope.() -> Unit,
) {
    val lightColors = lightColorScheme(
        surfaceContainer = AccorColor.NewColors.SurfaceContainerMid,
    )
    val darkColors = darkColorScheme(
        surfaceContainer = AccorColor.NewColors.SurfaceContainerMid,
    )
    CompositionLocalProvider(LocalContentColor provides androidx.compose.material.LocalContentColor.current) {
        androidx.compose.material3.MaterialTheme(
            colorScheme = if (MaterialTheme.colors.isLight) lightColors else darkColors,
        ) {
            DropdownMenu(
                modifier = modifier,
                expanded = expanded,
                onDismissRequest = onDismissRequest,
                offset = offset,
                scrollState = scrollState,
                properties = properties,
                shape = AccorShapes.large,
                content = content,
            )
        }
    }
}

@ThemePreviews
@Composable
private fun Preview() {
    AccorTheme {
        var isExpanded by remember { mutableStateOf(true) }

        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(17.dp)
            ) {
                AccorIconButton(
                    iconImageVector = Icons.Filled.Menu,
                    iconContentDescription = null,
                    testTagComponent = "",
                    onClick = { isExpanded = true },
                )
                AccorDropdownMenu(
                    expanded = isExpanded,
                    onDismissRequest = { isExpanded = false },
                ) {
                    repeat(4) {
                        AccorDropdownMenuItem(
                            text = "Menu Item $it",
                            leadingIcon = {
                                AccorIcon(
                                    imageVector = AccorIcons.Accor,
                                    contentDescription = null,
                                    testTagComponent = "",
                                )
                            },
                            testTagComponent = "",
                            onClick = {},
                        )
                    }
                }
            }
        }
    }
}
