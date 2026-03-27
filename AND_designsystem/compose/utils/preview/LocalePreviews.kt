package com.accor.designsystem.compose.utils.preview

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "LTR",
    group = "Locale",
    locale = "fr",
    fontScale = 1f,
    device = "spec:parent=pixel_9",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
@Preview(
    name = "RTL",
    group = "Locale",
    locale = "ar",
    fontScale = 1f,
    device = "spec:parent=pixel_9",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
annotation class LocalePreviews
