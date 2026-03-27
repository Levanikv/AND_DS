package com.accor.designsystem.compose.modifier.devicegyroscope

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue

@Stable
class AccorDeviceGyroscopeState {

    var roll by mutableFloatStateOf(0f)
        internal set
    var pitch by mutableFloatStateOf(0f)
        internal set
    var rollRatio by mutableFloatStateOf(0f)
        internal set
    var pitchRatio by mutableFloatStateOf(0f)
        internal set
}
