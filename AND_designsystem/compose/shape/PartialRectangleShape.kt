package com.accor.designsystem.compose.shape

import androidx.annotation.FloatRange
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import kotlin.math.max
import kotlin.math.min

class PartialRectangleShape(
    @FloatRange(from = 0.0, to = 1.0)
    private val widthFactor: Double = 1.0,
    @FloatRange(from = 0.0, to = 1.0)
    private val heightFactor: Double = 1.0,
    private val isRtl: Boolean = false,
) : Shape {

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val width = size.width * max(widthFactor, 0.0)
        val height = size.height * min(heightFactor, 1.0)
        val offset = if (isRtl) {
            Offset(size.width / 2, 0f)
        } else {
            Offset.Zero
        }
        return Outline.Rectangle(Rect(offset, Size(width.toFloat(), height.toFloat())))
    }
}
