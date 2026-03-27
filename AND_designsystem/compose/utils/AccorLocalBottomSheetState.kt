@file:Suppress("CompositionLocalAllowlist")

package com.accor.designsystem.compose.utils

import androidx.compose.material.navigation.BottomSheetNavigatorSheetState
import androidx.compose.runtime.staticCompositionLocalOf

val LocalAccorBottomSheetState = staticCompositionLocalOf<BottomSheetNavigatorSheetState?> { null }
