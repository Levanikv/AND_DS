package com.accor.designsystem.compose.modifier.sameHeight

import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.accorSameHeight(state: AccorSameHeightState) =
    composed {
        val density = LocalDensity.current

        onSizeChanged { size ->
            val itemHeight = density.run { size.height.toDp() }

            if (itemHeight > (state.minHeight ?: 0.dp)) {
                state.minHeight = itemHeight
            }
        }.defaultMinSize(minHeight = state.minHeight ?: Dp.Unspecified)
    }

class AccorSameHeightState(minHeight: Dp? = null) {

    internal var minHeight by mutableStateOf(minHeight)
}
