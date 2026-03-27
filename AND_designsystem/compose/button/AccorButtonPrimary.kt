package com.accor.designsystem.compose.button

import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material.ContentAlpha
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnPrimary
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceHigh
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography.captionStrong
import com.accor.designsystem.compose.AccorTypography.cta
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.utils.preview.ThemePreviews

@Composable
fun AccorButtonPrimary(
    modifier: Modifier = Modifier,
    sizeMode: AccorButtonSizeMode = AccorButtonSizeMode.DEFAULT,
    isOnImage: Boolean = false,
    text: String,
    icon: ImageVector? = null,
    isEnabled: Boolean = true,
    isLoading: Boolean = false,
    maxLines: Int = Int.MAX_VALUE,
    contentDescription: String = text,
    testTagComponent: String,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    onClick: () -> Unit,
) {
    AccorTheme(isInDarkTheme = if (isOnImage) false else !MaterialTheme.colors.isLight) {
        androidx.compose.material3.MaterialTheme(colorScheme = colorScheme(isOnImage)) {
            val containerColor = androidx.compose.material3.MaterialTheme.colorScheme.primary
            val contentColor = androidx.compose.material3.MaterialTheme.colorScheme.onPrimary
            val disabledContainerColor = if (MaterialTheme.colors.isLight) {
                OnSurfaceLow.copy(alpha = 0.25f).compositeOver(OnInverse)
            } else {
                AccorColor.NewColors.OnInversePrimary
            }
            val disabledContentColor = OnSurfaceHigh.copy(alpha = ContentAlpha.disabled)

            AccorButton(
                modifier = modifier,
                minWidth = sizeMode.minWidth,
                minHeight = sizeMode.minHeight,
                contentPadding = sizeMode.getContentPadding(hasIcon = icon != null),
                text = text,
                textStyle = if (sizeMode == AccorButtonSizeMode.SMALL) captionStrong else cta,
                icon = icon,
                iconSize = sizeMode.iconSize,
                iconSpacing = sizeMode.iconSpacing,
                isEnabled = isEnabled && !isLoading,
                isLoading = isLoading,
                loadingColor = if (isEnabled) contentColor else disabledContentColor,
                colors = ButtonDefaults.buttonColors(
                    disabledContainerColor = if (isEnabled) containerColor else disabledContainerColor,
                    disabledContentColor = if (isEnabled && isLoading) contentColor else disabledContentColor,
                ),
                backgroundColor = containerColor,
                maxLines = maxLines,
                contentDescription = contentDescription,
                testTagComponent = testTagComponent,
                interactionSource = interactionSource,
                onClick = onClick,
            )
        }
    }
}

@Composable
private fun colorScheme(isOnImage: Boolean): ColorScheme = if (MaterialTheme.colors.isLight) {
    lightColorScheme(
        primary = if (isOnImage) OnInverse else Primary,
        onPrimary = if (isOnImage) Primary else OnInverse,
    )
} else {
    darkColorScheme(
        primary = OnLoyaltyContainerLow,
        onPrimary = OnPrimary,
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
            AccorButtonPrimary(
                text = "Primary",
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                text = "Primary",
                isEnabled = true,
                isLoading = true,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                text = "Primary Disabled",
                isEnabled = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                text = "Primary Disabled",
                isEnabled = false,
                isLoading = true,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                text = "Primary with Icon",
                icon = Icons.Filled.Warning,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                text = "Primary with Icon",
                icon = Icons.Filled.Warning,
                isLoading = true,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                text = "Primary Disabled with Icon",
                isEnabled = false,
                icon = Icons.Filled.Warning,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                text = "Primary Disabled with Icon",
                isEnabled = false,
                isLoading = true,
                icon = Icons.Filled.Warning,
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@ThemePreviews
@Composable
private fun SmallPreview() {
    AccorTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colors.background),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AccorButtonPrimary(
                sizeMode = AccorButtonSizeMode.SMALL,
                text = "Primary",
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                sizeMode = AccorButtonSizeMode.SMALL,
                text = "Primary",
                isEnabled = true,
                isLoading = true,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                sizeMode = AccorButtonSizeMode.SMALL,
                text = "Primary Disabled",
                isEnabled = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                sizeMode = AccorButtonSizeMode.SMALL,
                text = "Primary Disabled",
                isEnabled = false,
                isLoading = true,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                sizeMode = AccorButtonSizeMode.SMALL,
                text = "Primary with Icon",
                icon = Icons.Filled.Warning,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                sizeMode = AccorButtonSizeMode.SMALL,
                text = "Primary with Icon",
                icon = Icons.Filled.Warning,
                isLoading = true,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                sizeMode = AccorButtonSizeMode.SMALL,
                text = "Primary Disabled with Icon",
                isEnabled = false,
                icon = Icons.Filled.Warning,
                testTagComponent = "",
                onClick = {},
            )
            AccorButtonPrimary(
                sizeMode = AccorButtonSizeMode.SMALL,
                text = "Primary Disabled with Icon",
                isEnabled = false,
                isLoading = true,
                icon = Icons.Filled.Warning,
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
                AccorButtonPrimary(
                    text = "Primary",
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    text = "Primary",
                    isEnabled = true,
                    isLoading = true,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    text = "Primary Disabled",
                    isEnabled = false,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    text = "Primary Disabled",
                    isEnabled = false,
                    isLoading = true,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    text = "Primary with Icon",
                    icon = Icons.Filled.Warning,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    text = "Primary with Icon",
                    icon = Icons.Filled.Warning,
                    isLoading = true,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    text = "Primary Disabled with Icon",
                    isEnabled = false,
                    icon = Icons.Filled.Warning,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    text = "Primary Disabled with Icon",
                    isEnabled = false,
                    isLoading = true,
                    icon = Icons.Filled.Warning,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun SmallOnImagePreview() {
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
                AccorButtonPrimary(
                    sizeMode = AccorButtonSizeMode.SMALL,
                    text = "Primary",
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    sizeMode = AccorButtonSizeMode.SMALL,
                    text = "Primary",
                    isEnabled = true,
                    isLoading = true,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    sizeMode = AccorButtonSizeMode.SMALL,
                    text = "Primary Disabled",
                    isEnabled = false,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    sizeMode = AccorButtonSizeMode.SMALL,
                    text = "Primary Disabled",
                    isEnabled = false,
                    isLoading = true,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    sizeMode = AccorButtonSizeMode.SMALL,
                    text = "Primary with Icon",
                    icon = Icons.Filled.Warning,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    sizeMode = AccorButtonSizeMode.SMALL,
                    text = "Primary with Icon",
                    icon = Icons.Filled.Warning,
                    isLoading = true,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    sizeMode = AccorButtonSizeMode.SMALL,
                    text = "Primary Disabled with Icon",
                    isEnabled = false,
                    icon = Icons.Filled.Warning,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
                AccorButtonPrimary(
                    sizeMode = AccorButtonSizeMode.SMALL,
                    text = "Primary Disabled with Icon",
                    isEnabled = false,
                    isLoading = true,
                    icon = Icons.Filled.Warning,
                    isOnImage = true,
                    testTagComponent = "",
                    onClick = {},
                )
            }
        }
    }
}
