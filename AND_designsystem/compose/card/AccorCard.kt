@file:Suppress("LongParameterList")

package com.accor.designsystem.compose.card

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography.h2
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.OnSafeClick
import com.accor.designsystem.compose.utils.preview.ThemePreviews

@Composable
fun AccorCard(
    modifier: Modifier = Modifier,
    shape: Shape = CardDefaults.shape,
    colors: CardColors = AccorCardDefaults.elevatedCardColors(),
    elevation: Dp = 1.dp,
    border: BorderStroke? = null,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    onClick: (() -> Unit)? = null,
    testTagComponent: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (onClick != null) {
        val onSafeClick = remember { OnSafeClick() }

        Card(
            modifier = modifier.accorTestTag(type = AccorTestTag.Type.Card, component = testTagComponent),
            shape = shape,
            colors = colors,
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = elevation),
            border = border,
            enabled = isEnabled,
            interactionSource = interactionSource,
            onClick = { onSafeClick.onClick(onClick) },
            content = content,
        )
    } else {
        Card(
            modifier = modifier.accorTestTag(type = AccorTestTag.Type.Card, component = testTagComponent),
            shape = shape,
            colors = colors,
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = elevation),
            border = border,
            content = content,
        )
    }
}

object AccorCardDefaults {

    @Composable
    fun elevatedCardColors(
        containerColor: Color = MaterialTheme.colors.surface,
        contentColor: Color = MaterialTheme.colors.contentColorFor(containerColor)
            .takeOrElse { LocalContentColor.current },
        disabledContainerColor: Color = containerColor,
        disabledContentColor: Color = contentColor.copy(alpha = DISABLED_ALPHA),
    ): CardColors = CardDefaults.elevatedCardColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )
}

private const val DISABLED_ALPHA = 0.38f

@ThemePreviews
@Composable
fun Preview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(all = 16.dp)
        ) {
            AccorCard(
                modifier = Modifier.padding(all = 8.dp),
                testTagComponent = "",
                onClick = {},
            ) {
                AccorText(
                    modifier = Modifier.padding(all = 8.dp),
                    text = AccorTextValue.String("Kikou"),
                    style = AccorTextStyle.H2,
                    testTagComponent = "",
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            AccorCard(
                modifier = Modifier.padding(all = 8.dp),
                testTagComponent = "",
                isEnabled = false,
                onClick = {},
            ) {
                AccorText(
                    modifier = Modifier.padding(all = 8.dp),
                    text = AccorTextValue.String("Kikou"),
                    style = AccorTextStyle.Custom(h2),
                    testTagComponent = "",
                )
            }
        }
    }
}
