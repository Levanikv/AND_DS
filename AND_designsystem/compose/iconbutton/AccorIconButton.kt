@file:Suppress("LongParameterList")

package com.accor.designsystem.compose.iconbutton

import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.preview.ThemePreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.DiningAndSpa

@Composable
fun AccorIconButton(
    modifier: Modifier = Modifier,
    iconImageVector: ImageVector,
    iconContentDescription: String?,
    iconSize: DpSize = DpSize(width = 24.dp, height = 24.dp),
    isEnabled: Boolean = true,
    colors: IconButtonColors = AccorIconButtonDefaults.iconButtonColors(contentColor = LocalContentColor.current),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    testTagComponent: String,
    onClick: () -> Unit,
) {
    IconButton(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Button, component = testTagComponent),
        enabled = isEnabled,
        colors = colors,
        interactionSource = interactionSource,
        onClick = onClick,
    ) {
        Icon(
            modifier = Modifier.size(iconSize),
            imageVector = iconImageVector,
            contentDescription = iconContentDescription,
        )
    }
}

@Composable
fun AccorIconButton(
    modifier: Modifier = Modifier,
    iconPainter: Painter,
    iconContentDescription: String?,
    iconSize: DpSize = DpSize(width = 24.dp, height = 24.dp),
    isEnabled: Boolean = true,
    colors: IconButtonColors = AccorIconButtonDefaults.iconButtonColors(contentColor = LocalContentColor.current),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    testTagComponent: String,
    onClick: () -> Unit,
) {
    IconButton(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Button, component = testTagComponent),
        enabled = isEnabled,
        colors = colors,
        interactionSource = interactionSource,
        onClick = onClick,
    ) {
        Icon(
            modifier = Modifier.size(iconSize),
            painter = iconPainter,
            contentDescription = iconContentDescription,
        )
    }
}

@Composable
fun AccorIconButton(
    modifier: Modifier = Modifier,
    iconBitmap: ImageBitmap,
    iconContentDescription: String?,
    iconSize: DpSize = DpSize(width = 24.dp, height = 24.dp),
    isEnabled: Boolean = true,
    colors: IconButtonColors = AccorIconButtonDefaults.iconButtonColors(contentColor = LocalContentColor.current),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    testTagComponent: String,
    onClick: () -> Unit,
) {
    IconButton(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Button, component = testTagComponent),
        enabled = isEnabled,
        colors = colors,
        interactionSource = interactionSource,
        onClick = onClick,
    ) {
        Icon(
            modifier = Modifier.size(iconSize),
            bitmap = iconBitmap,
            contentDescription = iconContentDescription,
        )
    }
}

object AccorIconButtonDefaults {

    @Composable
    fun iconButtonColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = androidx.compose.material3.LocalContentColor.current,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = contentColor.copy(alpha = DISABLED_ICON_OPACITY),
    ): IconButtonColors = IconButtonDefaults.iconButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )
}

private const val DISABLED_ICON_OPACITY = 0.38f

@ThemePreviews
@Composable
fun Preview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(all = 16.dp),
        ) {
            AccorIconButton(
                iconImageVector = AccorIcons.DiningAndSpa,
                iconContentDescription = null,
                testTagComponent = "",
                onClick = {},
            )
            Spacer(modifier = Modifier.height(16.dp))
            AccorIconButton(
                iconPainter = painterResource(R.drawable.ic_view_360),
                iconContentDescription = null,
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}
