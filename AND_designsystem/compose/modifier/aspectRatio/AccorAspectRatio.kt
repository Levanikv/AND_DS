package com.accor.designsystem.compose.modifier.aspectRatio

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed

@Suppress("UnnecessaryComposedModifier")
fun Modifier.accorAspectRatio(ratio: AccorAspectRatio): Modifier = composed {
    Modifier.aspectRatio(ratio = ratio.value)
}

@Suppress("MagicNumber")
enum class AccorAspectRatio(val value: Float) {

    RATIO_16_9(16F / 9F),
    RATIO_9_16(9F / 16F),
    RATIO_13_5(13F / 5F),
    RATIO_6_5(6F / 5F),
    RATIO_4_3(4F / 3F),
    RATIO_3_2(3F / 2F),
    RATIO_1_1(1F / 1F),
    RATIO_2_1(2F / 1F),
}
