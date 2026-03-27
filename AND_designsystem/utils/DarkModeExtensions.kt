package com.accor.designsystem.utils

import android.content.Context
import android.content.res.Configuration
import android.graphics.Color
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.WindowInsetsControllerCompat

fun Context.isDarkModeEnabled() = with(AppCompatDelegate.getDefaultNightMode()) {
    if (this == AppCompatDelegate.MODE_NIGHT_YES) true
    else if (this == AppCompatDelegate.MODE_NIGHT_NO) false
    else resources.configuration.uiMode.and(Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
}

fun Context.enableEdgeToEdge(
    darkStatusBar: Boolean = isDarkModeEnabled(),
    darkNavigationBar: Boolean = isDarkModeEnabled(),
) {
    val activity = this as? ComponentActivity ?: return

    activity.enableEdgeToEdge(
        statusBarStyle = SystemBarStyle.auto(
            lightScrim = Color.TRANSPARENT,
            darkScrim = Color.TRANSPARENT,
            detectDarkMode = { darkStatusBar },
        ),
        navigationBarStyle = SystemBarStyle.auto(
            lightScrim = Color.TRANSPARENT,
            darkScrim = Color.TRANSPARENT,
            detectDarkMode = { darkNavigationBar },
        ),
    )
}

fun Context.isStatusBarDark(): Boolean {
    val activity = this as? ComponentActivity ?: return false
    val view = activity.window.decorView

    return !WindowInsetsControllerCompat(window, view).isAppearanceLightStatusBars
}
