package com.accor.designsystem.compose.carousel

import androidx.compose.ui.graphics.painter.Painter

data class AccorCarouselMedia(
    val painter: Painter,
    val contractualLabel: String? = null,
)
