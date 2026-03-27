package com.accor.designsystem.compose.modifier.parallax

import androidx.annotation.FloatRange
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

fun Modifier.accorParallax(
    scrollYProvider: () -> Int = { 0 },
    scrollXProvider: () -> Int = { 0 },
    @FloatRange(from = 0.0, to = 1.0)
    parallax: Float = DEFAULT_PARALLAX,
): Modifier = graphicsLayer {
    translationY = -(scrollYProvider() * parallax)
    translationX = -(scrollXProvider() * parallax)
}

private const val DEFAULT_PARALLAX = 0.5F
