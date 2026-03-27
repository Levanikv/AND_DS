package com.accor.designsystem.compose.utils.preview

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "SmartphonePortrait",
    group = "Size",
    locale = "fr",
    fontScale = 1f,
    device = "spec:parent=pixel_9",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
@Preview(
    name = "SmartphoneLandscape",
    group = "Size",
    locale = "fr",
    fontScale = 1f,
    device = "spec:parent=pixel_9,orientation=landscape",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
@Preview(
    name = "SmartphoneSplitScreen",
    group = "Size",
    locale = "fr",
    fontScale = 1f,
    device = "spec:width=411.4dp,height=411.4dp",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
@Preview(
    name = "TabletPortrait",
    group = "Size",
    locale = "fr",
    fontScale = 1f,
    device = "spec:parent=pixel_tablet,orientation=portrait",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
@Preview(
    name = "TabletLandscape",
    group = "Size",
    locale = "fr",
    fontScale = 1f,
    device = "spec:parent=pixel_tablet",
    uiMode = UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFffffff,
)
annotation class SizePreviews
