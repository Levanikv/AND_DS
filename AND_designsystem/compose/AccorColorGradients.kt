package com.accor.designsystem.compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Suppress("MagicNumber")
object AccorColorGradients {

    val ClassicGradient
        @Composable
        get() = Brush.linearGradient(
            colors = listOf(AccorColorPrimitives.Stratos2, Color(0xFF37335C)),
            start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
            end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
        )
    val SilverGradient
        @Composable
        get() = Brush.linearGradient(
            colors = listOf(AccorColorPrimitives.Silver50, Color(0xFF919295)),
            start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
            end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
        )
    val GoldGradient
        @Composable
        get() = Brush.linearGradient(
            colors = listOf(AccorColorPrimitives.Gold61, Color(0xFFDDB969)),
            start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
            end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
        )
    val PlatinumGradient
        @Composable
        get() = Brush.linearGradient(
            colors = listOf(AccorColorPrimitives.Platinum27, Color(0xFF6A6F76)),
            start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
            end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
        )
    val DiamondGradient
        @Composable
        get() = Brush.linearGradient(
            colors = listOf(AccorColorPrimitives.Diamond76, Color(0xFFC8C8C8)),
            start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
            end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
        )
    val LimitlessGradient
        @Composable
        get() = Brush.linearGradient(
            colors = listOf(AccorColorPrimitives.Limitless0, Color(0xFF3B2F28)),
            start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
            end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
        )
}
