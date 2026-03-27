package com.accor.designsystem.compose.utils.preview

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "Small font",
    group = "Font Scales",
    locale = "fr",
    fontScale = 0.5f,
    device = "spec:parent=pixel_9",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
@Preview(
    name = "Large font",
    group = "Font Scales",
    locale = "fr",
    fontScale = 1.5f,
    device = "spec:parent=pixel_9",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
annotation class FontScalePreviews
