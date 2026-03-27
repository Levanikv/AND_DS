package com.accor.designsystem.compose.button

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.unit.dp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceHigh
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.clickable.accorClickable
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.preview.ThemePreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.TourismHandicap
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics

@Composable
fun AccorButtonTourismAndHandicap(
    modifier: Modifier = Modifier,
    text: String,
    contentDescription: String,
    testTagComponent: String,
    onClick: () -> Unit,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    AccorTheme(isInDarkTheme = !MaterialTheme.colors.isLight) {
        androidx.compose.material3.MaterialTheme(colorScheme = colorScheme()) {
            val contentColor = androidx.compose.material3.MaterialTheme.colorScheme.onPrimary
            Row(
                modifier = modifier
                    .defaultMinSize(minHeight = 36.dp)
                    .accorClickable(
                        interactionSource = interactionSource,
                        indication = null,
                        role = Role.Button,
                        onClickLabel = stringResource(com.accor.translations.R.string.common_see_more_accessibility),
                        onClick = onClick,
                    )
                    .accorClearAndSetSemantics {
                        this.contentDescription = contentDescription
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                AccorIcon(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(shape = RoundedCornerShape(56.dp))
                        .border(
                            width = 1.dp,
                            color = AccorColor.NewColors.OutlineLow,
                            shape = RoundedCornerShape(56.dp)
                        )
                        .indication(interactionSource = interactionSource, indication = LocalIndication.current)
                        .padding(4.dp),
                    imageVector = AccorIcons.TourismHandicap,
                    tint = contentColor,
                    contentDescription = null,
                    testTagComponent = testTagComponent,
                )
                Spacer(modifier = Modifier.width(8.dp))
                AccorText(
                    text = AccorTextValue.String(text),
                    style = AccorTextStyle.Custom(AccorTypography.body3Strong.copy(contentColor)),
                    testTagComponent = testTagComponent,
                )
            }
        }
    }
}

@Composable
private fun colorScheme(): ColorScheme = if (MaterialTheme.colors.isLight) {
    lightColorScheme(
        primary = OnSurfaceHigh,
        onPrimary = OnSurfaceHigh,
        outline = OnSurfaceHigh,
    )
} else {
    darkColorScheme(
        primary = OnLoyaltyContainerLow,
        onPrimary = OnLoyaltyContainerLow,
        outline = OnLoyaltyContainerLow,
    )
}

@ThemePreviews
@Composable
private fun DefaultPreview() {
    AccorTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colors.background),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AccorButtonTourismAndHandicap(
                text = "Tourisme et handicap",
                contentDescription = "",
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonTourismAndHandicap(
                text = "Tourisme et handicap",
                contentDescription = "",
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonTourismAndHandicap(
                text = "Tourisme et handicap Disabled",
                contentDescription = "",
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonTourismAndHandicap(
                text = "Tourisme et handicap Disabled",
                contentDescription = "",
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@ThemePreviews
@Composable
private fun DefaultOnImagePreview() {
    AccorTheme {
        Box {
            AccorImage(
                modifier = Modifier.matchParentSize(),
                painter = painterResource(R.drawable.ic_card_all_ibis),
                contentScale = ContentScale.Crop,
                contentDescription = null,
                testTagComponent = "",
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AccorButtonTourismAndHandicap(
                    text = "Tourisme et handicap",
                    contentDescription = "",
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonTourismAndHandicap(
                    text = "Tourisme et handicap",
                    contentDescription = "",
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonTourismAndHandicap(
                    text = "Tourisme et handicap Disabled",
                    contentDescription = "",
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonTourismAndHandicap(
                    text = "Tourisme et handicap Disabled",
                    contentDescription = "",
                    testTagComponent = "",
                    onClick = {},
                )
            }
        }
    }
}
