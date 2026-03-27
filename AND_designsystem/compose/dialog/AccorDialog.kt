@file:Suppress("LongParameterList", "LongMethod")

package com.accor.designsystem.compose.dialog

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.window.DialogProperties
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.button.AccorButtonTextLink
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorAlertDialog(
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    iconTint: Color? = LocalContentColor.current,
    title: String? = null,
    message: String? = null,
    confirmButton: AccorAlertDialogButton,
    dismissButton: AccorAlertDialogButton? = null,
    dismissOnClickOutside: Boolean = true,
    testTagComponent: String,
) {
    AlertDialog(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Alert, component = testTagComponent),
        onDismissRequest = { dismissButton?.onClick?.invoke() },
        icon = icon?.let {
            {
                Image(
                    modifier = Modifier.accorTestTag(
                        type = AccorTestTag.Type.Image,
                        component = "${testTagComponent}Icon",
                    ),
                    imageVector = it,
                    colorFilter = iconTint
                        ?.takeIf { tint -> tint.isSpecified }
                        ?.let { tint -> ColorFilter.tint(tint) },
                    contentDescription = null,
                )
            }
        },
        title = title?.let {
            {
                Text(
                    modifier = Modifier.accorTestTag(
                        type = AccorTestTag.Type.Text,
                        component = "${testTagComponent}Title",
                    ),
                    text = it,
                )
            }
        },
        text = message?.let {
            {
                Text(
                    modifier = Modifier.accorTestTag(
                        type = AccorTestTag.Type.Text,
                        component = "${testTagComponent}Message",
                    ),
                    text = it,
                )
            }
        },
        confirmButton = {
            AccorButtonTextLink(
                text = confirmButton.text,
                testTagComponent = "${testTagComponent}ConfirmButton",
                onClick = confirmButton.onClick,
            )
        },
        dismissButton = dismissButton?.let {
            {
                AccorButtonTextLink(
                    text = it.text,
                    testTagComponent = "${testTagComponent}DismissButton",
                    onClick = it.onClick,
                )
            }
        },
        containerColor = AccorColor.NewColors.SurfaceContainerLow,
        iconContentColor = AccorColor.NewColors.Primary,
        titleContentColor = AccorColor.NewColors.OnSurfaceHigh,
        textContentColor = AccorColor.NewColors.OnSurfaceMid,
        properties = DialogProperties(
            dismissOnBackPress = dismissOnClickOutside,
            dismissOnClickOutside = dismissOnClickOutside,
        ),
    )
}

@Composable
fun AccorAlertDialog(
    modifier: Modifier = Modifier,
    icon: Painter,
    title: String? = null,
    message: String? = null,
    confirmButton: AccorAlertDialogButton,
    dismissButton: AccorAlertDialogButton? = null,
    dismissOnClickOutside: Boolean = true,
    testTagComponent: String,
) {
    AlertDialog(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Alert, component = testTagComponent),
        onDismissRequest = { dismissButton?.onClick?.invoke() },
        icon = {
            Image(
                modifier = Modifier.accorTestTag(
                    type = AccorTestTag.Type.Image,
                    component = "${testTagComponent}Icon",
                ),
                painter = icon,
                contentDescription = null,
            )
        },
        title = title?.let {
            {
                Text(
                    modifier = Modifier.accorTestTag(
                        type = AccorTestTag.Type.Text,
                        component = "${testTagComponent}Title",
                    ),
                    text = it,
                )
            }
        },
        text = message?.let {
            {
                Text(
                    modifier = Modifier.accorTestTag(
                        type = AccorTestTag.Type.Text,
                        component = "${testTagComponent}Message",
                    ),
                    text = it,
                )
            }
        },
        confirmButton = {
            AccorButtonTextLink(
                text = confirmButton.text,
                testTagComponent = "${testTagComponent}ConfirmButton",
                onClick = confirmButton.onClick,
            )
        },
        dismissButton = dismissButton?.let {
            {
                AccorButtonTextLink(
                    text = it.text,
                    testTagComponent = "${testTagComponent}DismissButton",
                    onClick = it.onClick,
                )
            }
        },
        containerColor = AccorColor.NewColors.SurfaceContainerLow,
        iconContentColor = AccorColor.NewColors.Primary,
        titleContentColor = AccorColor.NewColors.OnSurfaceHigh,
        textContentColor = AccorColor.NewColors.OnSurfaceMid,
        properties = DialogProperties(
            dismissOnBackPress = dismissOnClickOutside,
            dismissOnClickOutside = dismissOnClickOutside,
        ),
    )
}

data class AccorAlertDialogButton(
    val text: String,
    val onClick: () -> Unit,
)

@AccorPreviews
@Composable
private fun WithoutIconPreview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
        ) {
            AccorAlertDialog(
                title = "Title",
                message = "Message",
                confirmButton = AccorAlertDialogButton(text = "Ok", onClick = {}),
                dismissButton = AccorAlertDialogButton(text = "Dismiss", onClick = {}),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun WithIconImageVectorPreview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
        ) {
            AccorAlertDialog(
                icon = Icons.Filled.CalendarToday,
                title = "Title",
                message = "Message",
                confirmButton = AccorAlertDialogButton(text = "Ok", onClick = {}),
                dismissButton = AccorAlertDialogButton(text = "Dismiss", onClick = {}),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun WithIconPainterPreview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
        ) {
            AccorAlertDialog(
                icon = painterResource(R.drawable.ic_view_360),
                title = "Title",
                message = "Message",
                confirmButton = AccorAlertDialogButton(text = "Ok", onClick = {}),
                dismissButton = AccorAlertDialogButton(text = "Dismiss", onClick = {}),
                testTagComponent = "",
            )
        }
    }
}
