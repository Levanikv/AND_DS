package com.accor.designsystem.swipeablecardstack

import androidx.compose.runtime.Composable

data class AccorSwipeableCardContent(
    val content: @Composable () -> Unit,
    val onClick: () -> Unit = {},
    val impressionHit: String? = null,
)
