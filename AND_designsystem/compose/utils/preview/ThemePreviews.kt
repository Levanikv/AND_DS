package com.accor.designsystem.compose.utils.preview

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "Light Theme",
    group = "Theme",
    locale = "fr",
    fontScale = 1f,
    device = "spec:parent=pixel_9",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
@Preview(
    name = "Dark Theme",
    group = "Theme",
    locale = "fr",
    fontScale = 1f,
    device = "spec:parent=pixel_9",
    uiMode = UI_MODE_NIGHT_YES,
    showBackground = true,
    backgroundColor = 0xFF070518,
)
annotation class ThemePreviews
