package com.accor.designsystem.compose.divider

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.utils.accorFillMaxHeight
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorDividerHorizontal(
    modifier: Modifier = Modifier,
    mode: AccorDividerMode = AccorDividerMode.DEFAULT,
    color: Color = MaterialTheme.colors.onSurface.copy(alpha = DIVIDER_ALPHA),
    thickness: Dp = DividerDefaults.Thickness,
) {
    when (mode) {
        AccorDividerMode.DEFAULT -> {
            Divider(modifier = modifier, color = color, thickness = thickness)
        }

        AccorDividerMode.DASH -> {
            val density = LocalDensity.current
            val dashWidth = density.run { 4.dp.toPx() }
            val dashSpacing = density.run { 6.dp.toPx() }

            Canvas(
                modifier = modifier
                    .accorFillMaxWidth()
                    .height(thickness),
            ) {
                drawLine(
                    color = color,
                    strokeWidth = density.run { thickness.toPx() },
                    start = Offset(0F, size.height / 2F),
                    end = Offset(size.width, size.height / 2F),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashWidth, dashSpacing)),
                    cap = StrokeCap.Round,
                )
            }
        }
    }
}

@Composable
fun AccorDividerVertical(
    modifier: Modifier = Modifier,
    mode: AccorDividerMode = AccorDividerMode.DEFAULT,
    color: Color = MaterialTheme.colors.onSurface.copy(alpha = DIVIDER_ALPHA),
    thickness: Dp = DividerDefaults.Thickness,
) {
    when (mode) {
        AccorDividerMode.DEFAULT -> {
            val targetThickness = if (thickness == Dp.Hairline) {
                (1f / LocalDensity.current.density).dp
            } else {
                thickness
            }

            Box(
                modifier
                    .accorFillMaxHeight()
                    .width(targetThickness)
                    .background(color = color),
            )
        }

        AccorDividerMode.DASH -> {
            val density = LocalDensity.current
            val dashHeight = density.run { 4.dp.toPx() }
            val dashSpacing = density.run { 6.dp.toPx() }

            Canvas(
                modifier = modifier
                    .accorFillMaxHeight()
                    .width(thickness),
            ) {
                drawLine(
                    color = color,
                    strokeWidth = density.run { thickness.toPx() },
                    start = Offset(size.width / 2F, 0F),
                    end = Offset(size.width / 2F, size.height),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashHeight, dashSpacing)),
                    cap = StrokeCap.Round,
                )
            }
        }
    }
}

enum class AccorDividerMode {

    DEFAULT,
    DASH,
}

@AccorPreviews
@Composable
private fun AccorDividerHorizontalPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            Box(
                modifier = Modifier.size(width = 100.dp, height = 50.dp),
                contentAlignment = Alignment.Center,
            ) {
                AccorDividerHorizontal()
            }
            Box(
                modifier = Modifier.size(width = 100.dp, height = 50.dp),
                contentAlignment = Alignment.Center,
            ) {
                AccorDividerHorizontal(mode = AccorDividerMode.DASH)
            }
        }
    }
}

@AccorPreviews
@Composable
private fun AccorDividerVerticalPreview() {
    AccorTheme {
        Row(modifier = Modifier.background(MaterialTheme.colors.background)) {
            Box(
                modifier = Modifier.size(width = 50.dp, height = 100.dp),
                contentAlignment = Alignment.Center,
            ) {
                AccorDividerVertical()
            }
            Box(
                modifier = Modifier.size(width = 50.dp, height = 100.dp),
                contentAlignment = Alignment.Center,
            ) {
                AccorDividerVertical(mode = AccorDividerMode.DASH)
            }
        }
    }
}

private const val DIVIDER_ALPHA = 0.12f
