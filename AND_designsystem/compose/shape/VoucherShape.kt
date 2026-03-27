@file:Suppress("CyclomaticComplexMethod", "LongMethod")

package com.accor.designsystem.compose.shape

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.surface.AccorSurface

class VoucherShape(private val mode: Mode) : Shape {

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        return Outline.Generic(
            path = when (mode) {
                is Mode.TopAndBottom -> {
                    val topHeight = size.height.div(2)

                    getTopPath(
                        width = size.width,
                        height = topHeight,
                        topRadius = density.run { mode.topCornerRadius.toPx() },
                        bottomRadius = density.run { mode.middleCornerRadius.toPx() },
                    ).apply {
                        addPath(
                            path = getBottomPath(
                                width = size.width,
                                height = size.height - topHeight,
                                topRadius = density.run { mode.middleCornerRadius.toPx() },
                                bottomRadius = density.run { mode.bottomCornerRadius.toPx() },
                            ),
                            offset = Offset(x = 0F, y = topHeight),
                        )
                        close()
                    }
                }

                is Mode.OnlyTop -> {
                    getTopPath(
                        width = size.width,
                        height = size.height,
                        topRadius = density.run { mode.topCornerRadius.toPx() },
                        bottomRadius = density.run { mode.bottomCornerRadius.toPx() },
                    )
                }

                is Mode.OnlyBottom -> {
                    getBottomPath(
                        width = size.width,
                        height = size.height,
                        topRadius = density.run { mode.topCornerRadius.toPx() },
                        bottomRadius = density.run { mode.bottomCornerRadius.toPx() },
                    )
                }

                is Mode.StartAndEnd -> {
                    val startWidth = size.width.div(2)

                    getStartPath(
                        width = startWidth,
                        height = size.height,
                        startRadius = density.run { mode.startCornerRadius.toPx() },
                        endRadius = density.run { mode.middleCornerRadius.toPx() },
                    ).apply {
                        addPath(
                            path = getEndPath(
                                width = size.width - startWidth,
                                height = size.height,
                                startRadius = density.run { mode.middleCornerRadius.toPx() },
                                endRadius = density.run { mode.endCornerRadius.toPx() },
                            ),
                            offset = Offset(x = startWidth, y = 0F),
                        )
                        close()
                    }
                }
                is Mode.OnlyStart -> if (layoutDirection == LayoutDirection.Ltr) {
                    getStartPath(
                        width = size.width,
                        height = size.height,
                        startRadius = density.run { mode.startCornerRadius.toPx() },
                        endRadius = density.run { mode.endCornerRadius.toPx() },
                    )
                } else {
                    getEndPath(
                        width = size.width,
                        height = size.height,
                        startRadius = density.run { mode.startCornerRadius.toPx() },
                        endRadius = density.run { mode.endCornerRadius.toPx() },
                    )
                }

                is Mode.OnlyEnd -> if (layoutDirection == LayoutDirection.Ltr) {
                    getEndPath(
                        width = size.width,
                        height = size.height,
                        startRadius = density.run { mode.startCornerRadius.toPx() },
                        endRadius = density.run { mode.endCornerRadius.toPx() },
                    )
                } else {
                    getStartPath(
                        width = size.width,
                        height = size.height,
                        startRadius = density.run { mode.startCornerRadius.toPx() },
                        endRadius = density.run { mode.endCornerRadius.toPx() },
                    )
                }
            }
        )
    }

    override fun equals(other: Any?): Boolean = other is VoucherShape && other.mode == mode

    override fun hashCode(): Int = javaClass.hashCode() + mode.hashCode()

    private fun getTopPath(
        width: Float,
        height: Float,
        topRadius: Float,
        bottomRadius: Float,
    ): Path = Path().apply {
        moveTo(topRadius, 0F)
        lineTo(width - topRadius, 0F)
        arcTo(
            rect = Rect(
                left = width - topRadius.times(2),
                top = 0F,
                right = width,
                bottom = topRadius.times(2),
            ),
            startAngleDegrees = 270F,
            sweepAngleDegrees = 90F,
            forceMoveTo = false,
        )
        lineTo(width, height - bottomRadius)
        relativeQuadraticBezierTo(dx1 = -bottomRadius, dy1 = 0F, dx2 = -bottomRadius, dy2 = bottomRadius)
        lineTo(bottomRadius, height)
        relativeQuadraticBezierTo(dx1 = 0F, dy1 = -bottomRadius, dx2 = -bottomRadius, dy2 = -bottomRadius)
        lineTo(0F, topRadius)
        arcTo(
            rect = Rect(
                left = 0F,
                top = 0F,
                right = topRadius.times(2),
                bottom = topRadius.times(2),
            ),
            startAngleDegrees = 180F,
            sweepAngleDegrees = 90F,
            forceMoveTo = false,
        )
        close()
    }

    private fun getBottomPath(
        width: Float,
        height: Float,
        topRadius: Float,
        bottomRadius: Float,
    ): Path = Path().apply {
        moveTo(topRadius, 0F)
        lineTo(width - topRadius, 0F)
        relativeQuadraticBezierTo(dx1 = 0F, dy1 = topRadius, dx2 = topRadius, dy2 = topRadius)
        lineTo(width, height - bottomRadius)
        arcTo(
            rect = Rect(
                left = width - bottomRadius.times(2),
                top = height - bottomRadius.times(2),
                right = width,
                bottom = height,
            ),
            startAngleDegrees = 0F,
            sweepAngleDegrees = 90F,
            forceMoveTo = false,
        )
        lineTo(bottomRadius, height)
        arcTo(
            rect = Rect(
                left = 0F,
                top = height - bottomRadius.times(2),
                right = bottomRadius.times(2),
                bottom = height,
            ),
            startAngleDegrees = 90F,
            sweepAngleDegrees = 90F,
            forceMoveTo = false,
        )
        lineTo(0F, topRadius)
        relativeQuadraticBezierTo(dx1 = topRadius, dy1 = 0F, dx2 = topRadius, dy2 = -topRadius)
        close()
    }

    private fun getStartPath(
        width: Float,
        height: Float,
        startRadius: Float,
        endRadius: Float,
    ): Path = Path().apply {
        moveTo(startRadius, 0F)
        lineTo(width - endRadius, 0F)
        relativeQuadraticBezierTo(dx1 = 0F, dy1 = endRadius, dx2 = endRadius, dy2 = endRadius)
        lineTo(width, height - endRadius)
        relativeQuadraticBezierTo(dx1 = -endRadius, dy1 = 0F, dx2 = -endRadius, dy2 = endRadius)
        lineTo(startRadius, height)
        arcTo(
            rect = Rect(
                left = 0F,
                top = height - startRadius.times(2),
                right = startRadius.times(2),
                bottom = height,
            ),
            startAngleDegrees = 90F,
            sweepAngleDegrees = 90F,
            forceMoveTo = false,
        )
        lineTo(0F, startRadius)
        arcTo(
            rect = Rect(
                left = 0F,
                top = 0F,
                right = startRadius.times(2),
                bottom = startRadius.times(2),
            ),
            startAngleDegrees = 180F,
            sweepAngleDegrees = 90F,
            forceMoveTo = false,
        )
        close()
    }

    private fun getEndPath(
        width: Float,
        height: Float,
        startRadius: Float,
        endRadius: Float,
    ): Path = Path().apply {
        moveTo(startRadius, 0F)
        lineTo(width - endRadius, 0F)
        arcTo(
            rect = Rect(
                left = width - endRadius.times(2),
                top = 0F,
                right = width,
                bottom = endRadius.times(2),
            ),
            startAngleDegrees = 270F,
            sweepAngleDegrees = 90F,
            forceMoveTo = false,
        )
        lineTo(width, height - endRadius)
        arcTo(
            rect = Rect(
                left = width - endRadius.times(2),
                top = height - endRadius.times(2),
                right = width,
                bottom = height,
            ),
            startAngleDegrees = 0F,
            sweepAngleDegrees = 90F,
            forceMoveTo = false,
        )
        lineTo(startRadius, height)
        relativeQuadraticBezierTo(dx1 = 0F, dy1 = -startRadius, dx2 = -startRadius, dy2 = -startRadius)
        lineTo(0F, startRadius)
        relativeQuadraticBezierTo(dx1 = startRadius, dy1 = 0F, dx2 = startRadius, dy2 = -startRadius)
        close()
    }

    sealed interface Mode {

        data class TopAndBottom(
            val topCornerRadius: Dp = 12.dp,
            val middleCornerRadius: Dp = 6.dp,
            val bottomCornerRadius: Dp = 12.dp,
        ) : Mode

        data class OnlyTop(
            val topCornerRadius: Dp = 12.dp,
            val bottomCornerRadius: Dp = 6.dp,
        ) : Mode

        data class OnlyBottom(
            val topCornerRadius: Dp = 6.dp,
            val bottomCornerRadius: Dp = 12.dp,
        ) : Mode

        data class StartAndEnd(
            val startCornerRadius: Dp = 12.dp,
            val middleCornerRadius: Dp = 6.dp,
            val endCornerRadius: Dp = 12.dp,
        ) : Mode

        data class OnlyStart(
            val startCornerRadius: Dp = 12.dp,
            val endCornerRadius: Dp = 6.dp,
        ) : Mode

        data class OnlyEnd(
            val startCornerRadius: Dp = 6.dp,
            val endCornerRadius: Dp = 12.dp,
        ) : Mode
    }
}

@Preview
@Composable
private fun TopAndBottomPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AccorSurface(
                modifier = Modifier.size(200.dp),
                shape = VoucherShape(mode = VoucherShape.Mode.TopAndBottom()),
                elevation = 4.dp,
            ) {}
            AccorSurface(
                modifier = Modifier.size(width = 200.dp, height = 100.dp),
                shape = VoucherShape(mode = VoucherShape.Mode.OnlyTop()),
                elevation = 4.dp,
            ) {}
            AccorSurface(
                modifier = Modifier.size(width = 200.dp, height = 100.dp),
                shape = VoucherShape(mode = VoucherShape.Mode.OnlyBottom()),
                elevation = 4.dp,
            ) {}
        }
    }
}

@Preview
@Composable
private fun StartAndEndPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AccorSurface(
                modifier = Modifier.size(width = 200.dp, height = 100.dp),
                shape = VoucherShape(mode = VoucherShape.Mode.StartAndEnd()),
                elevation = 4.dp,
            ) {}
            AccorSurface(
                modifier = Modifier.size(width = 200.dp, height = 100.dp),
                shape = VoucherShape(mode = VoucherShape.Mode.OnlyStart()),
                elevation = 4.dp,
            ) {}
            AccorSurface(
                modifier = Modifier.size(width = 200.dp, height = 100.dp),
                shape = VoucherShape(mode = VoucherShape.Mode.OnlyEnd()),
                elevation = 4.dp,
            ) {}
        }
    }
}
