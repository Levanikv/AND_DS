package com.accor.designsystem.compose.modifier.windowinsets

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.platform.LocalDensity
import com.accor.designsystem.compose.utils.getBottom
import com.accor.designsystem.compose.utils.getTop

// NavigationBar
fun Modifier.navigationBarsPaddingBottom() = composed {
    windowInsetsPadding(WindowInsets.navigationBarsBottom)
}

fun Modifier.navigationBarsBottomHeight() = composed {
    windowInsetsBottomHeight(WindowInsets.navigationBarsBottom)
}

@Composable
fun getNavigationBarHeightDp() = WindowInsets.navigationBarsBottom.getBottom()

@Composable
fun getNavigationBarHeightPx() = with(LocalDensity.current) {
    WindowInsets.navigationBarsBottom.getBottom(this).toFloat()
}

val WindowInsets.Companion.navigationBarsBottom: WindowInsets
    @Composable
    @NonRestartableComposable
    get() = WindowInsets.navigationBars.only(WindowInsetsSides.Bottom)

// StatusBar
@Composable
fun getStatusBarHeightDp() = WindowInsets.statusBars.getTop()

@Composable
fun getStatusBarHeightPx() = with(LocalDensity.current) {
    WindowInsets.statusBars.getTop(this).toFloat()
}
