package com.accor.designsystem.compose.utils

import androidx.compose.ui.graphics.Color

fun Color.lighten(
    // ratio between 0 and 1. 0 = no change to color, and 1 result in full white
    ratio: Float,
): Color = copy(
    red = red + ((1 - red) * ratio),
    blue = blue + ((1 - blue) * ratio),
    green = green + ((1 - green) * ratio),
)
