package com.accor.designsystem.compose.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

val LocalAccorFontScale = staticCompositionLocalOf { AccorFontScale() }

data class AccorFontScale(
    val fontScale: Float = 1.0f,
    val isLarge: Boolean = false,
    val isExtraLarge: Boolean = false,
)

private const val LARGE_FONT_SCALE = 1.3f
private const val EXTRA_LARGE_FONT_SCALE = 2.0f

@Composable
fun isFontScaleLarge(): Boolean {
    return LocalDensity.current.fontScale >= LARGE_FONT_SCALE
}

@Composable
fun isFontScaleExtraLarge(): Boolean {
    return LocalDensity.current.fontScale >= EXTRA_LARGE_FONT_SCALE
}

@Composable
fun TextUnit.spMaxScale(
    maxScale: Float,
) = this.value.toInt().spMaxScale(maxScale)

@Composable
fun Int.spMaxScale(maxScale: Float): TextUnit {
    val value: Int = this
    return with(LocalAccorFontScale.current) {
        if (fontScale <= maxScale) {
            value.sp
        } else {
            val textSize = value * maxScale / fontScale
            textSize.sp
        }
    }
}
