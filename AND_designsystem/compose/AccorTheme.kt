package com.accor.designsystem.compose

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.LocalContentColor
import androidx.compose.material.LocalElevationOverlay
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Shapes
import androidx.compose.material.Typography
import androidx.compose.material3.LocalMinimumInteractiveComponentEnforcement
import androidx.compose.material3.LocalTonalElevationEnabled
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionContext
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import com.accor.designsystem.compose.AccorShapes.large
import com.accor.designsystem.compose.AccorShapes.medium
import com.accor.designsystem.compose.AccorShapes.small
import com.accor.designsystem.compose.AccorTypography.body1
import com.accor.designsystem.compose.AccorTypography.body2
import com.accor.designsystem.compose.AccorTypography.caption
import com.accor.designsystem.compose.AccorTypography.cta
import com.accor.designsystem.compose.AccorTypography.h1
import com.accor.designsystem.compose.AccorTypography.h2
import com.accor.designsystem.compose.AccorTypography.subtitle
import com.accor.designsystem.compose.utils.AccorFontScale
import com.accor.designsystem.compose.utils.LocalAccorFontScale
import com.accor.designsystem.compose.utils.accorLocalElevationOverlay
import com.accor.designsystem.compose.utils.isFontScaleExtraLarge
import com.accor.designsystem.compose.utils.isFontScaleLarge
import com.accor.designsystem.utils.isDarkModeEnabled

@Composable
@Suppress("LongMethod")
fun AccorTheme(isInDarkTheme: Boolean? = null, content: @Composable () -> Unit) {
    val isDarkMode = isInDarkTheme ?: LocalContext.current.isDarkModeEnabled()
    val lightMaterialColor = AccorColor.Palette.lightMaterialColor
    val darkMaterialColor = AccorColor.Palette.darkMaterialColor
    val accorFontScale = AccorFontScale(
        fontScale = LocalDensity.current.fontScale,
        isLarge = isFontScaleLarge(),
        isExtraLarge = isFontScaleExtraLarge(),
    )
    val accorLocalContentColor = if (isDarkMode) darkMaterialColor.onBackground else lightMaterialColor.onBackground
    MaterialTheme(
        colors = if (isDarkMode) darkMaterialColor else lightMaterialColor,
        typography = Typography(
            h1 = h1,
            h2 = h2,
            subtitle1 = subtitle,
            body1 = body1,
            body2 = body2,
            button = cta,
            caption = caption,
        ),
        shapes = Shapes(
            small = small,
            medium = medium,
            large = large,
        ),
    ) {
        CompositionLocalProvider(
            LocalAccorFontScale provides accorFontScale,
            LocalElevationOverlay provides accorLocalElevationOverlay,
            LocalTonalElevationEnabled provides false,
            LocalContentColor provides accorLocalContentColor,
            androidx.compose.material3.LocalContentColor provides accorLocalContentColor,
            LocalMinimumInteractiveComponentEnforcement provides true,
            LocalTextSelectionColors provides if (isDarkMode) {
                TextSelectionColors(
                    handleColor = darkMaterialColor.onBackground,
                    backgroundColor = darkMaterialColor.onBackground.copy(alpha = 0.4F),
                )
            } else {
                LocalTextSelectionColors.current
            },
        ) {
            content()
        }
    }
}

fun ComponentActivity.setAccorContent(parent: CompositionContext? = null, content: @Composable () -> Unit) {
    setContent(parent) { AccorTheme(content = content) }
}

fun ComposeView.setAccorContent(content: @Composable () -> Unit) {
    setContent { AccorTheme(content = content) }
}
