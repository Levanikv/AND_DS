package com.accor.designsystem.compose.utils

import androidx.compose.material.ElevationOverlay
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

// Used to not change Surface background color when DarkTheme is enabled.
val accorLocalElevationOverlay = object : ElevationOverlay {
    @ReadOnlyComposable
    @Composable
    override fun apply(color: Color, elevation: Dp): Color = color
}
