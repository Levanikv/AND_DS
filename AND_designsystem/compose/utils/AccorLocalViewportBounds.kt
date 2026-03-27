package com.accor.designsystem.compose.utils

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.layout.LayoutBoundsHolder

val LocalAccorViewportBounds = staticCompositionLocalOf { LayoutBoundsHolder() }
