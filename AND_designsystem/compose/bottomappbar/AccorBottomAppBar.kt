package com.accor.designsystem.compose.bottomappbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.button.AccorButtonPrimary
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.surface.AccorSurface
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorBottomAppBar(
    modifier: Modifier = Modifier,
    mode: AccorBottomAppBarMode,
    backgroundMode: AccorBottomAppBarBackgroundMode = AccorBottomAppBarBackgroundMode.OPAQUE,
    shouldBeAboveIme: Boolean = true,
) {
    AccorSurface(
        modifier = modifier
            .accorFillMaxWidth()
            .background(backgroundMode.getBackgroundBrush())
            .onlyIf(backgroundMode.hasElevation) { shadow() },
        containerColor = backgroundMode.getBackgroundColor(),
        content = {
            Box(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .windowInsetsPadding(
                        WindowInsets.systemBars.union(WindowInsets.displayCutout)
                            .only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom)
                    )
                    .onlyIf(shouldBeAboveIme) { imePadding() }
                    .defaultMinSize(minHeight = BottomAppBarMinHeight),
                contentAlignment = Alignment.Center,
                content = mode.content,
            )
        },
    )
}

@Suppress("LongParameterList")
private fun Modifier.shadow(
    color: Color = Color.Black,
    alpha: Float = 0.18f,
    cornersRadius: Dp = 0.dp,
    shadowBlurRadius: Dp = 4.dp,
    offsetY: Dp = 0.dp,
    offsetX: Dp = 0.dp
) = drawBehind {
    val shadowColor = color.copy(alpha = alpha).toArgb()
    val transparentColor = color.copy(alpha = 0f).toArgb()

    drawIntoCanvas {
        val paint = Paint()
        val frameworkPaint = paint.asFrameworkPaint()
        frameworkPaint.color = transparentColor
        frameworkPaint.setShadowLayer(
            shadowBlurRadius.toPx(),
            offsetX.toPx(),
            offsetY.toPx(),
            shadowColor,
        )
        it.drawRoundRect(
            left = 0f,
            top = 0f,
            right = this.size.width,
            bottom = this.size.height,
            radiusX = cornersRadius.toPx(),
            radiusY = cornersRadius.toPx(),
            paint = paint,
        )
    }
}

sealed class AccorBottomAppBarMode(
    open val content: (@Composable BoxScope.() -> Unit),
) {

    data class Button(
        val text: String,
        val icon: ImageVector? = null,
        val isEnabled: Boolean = true,
        val isLoading: Boolean = false,
        val contentDescription: String? = null,
        val testTagComponent: String,
        val isFullWidth: Boolean = true,
        val onClick: (() -> Unit),
    ) : AccorBottomAppBarMode(
        content = {
            AccorButtonPrimary(
                modifier = Modifier
                    .onlyIfNotNull(contentDescription) { semantics { this.contentDescription = it } }
                    .onlyIf(isFullWidth) { accorFillMaxWidth() }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                text = text,
                icon = icon,
                isEnabled = isEnabled,
                isLoading = isLoading,
                testTagComponent = testTagComponent,
                onClick = onClick,
            )
        }
    )

    data class Custom(
        override val content: (@Composable BoxScope.() -> Unit),
    ) : AccorBottomAppBarMode(
        content = content,
    )
}

enum class AccorBottomAppBarBackgroundMode(val hasElevation: Boolean) {

    OPAQUE(hasElevation = true),
    GRADIENT(hasElevation = false),
    ;

    @Composable
    fun getBackgroundColor(): Color = when (this) {
        OPAQUE -> getColor(light = MaterialTheme.colors.surface, dark = SurfaceContainerMid)
        GRADIENT -> Color.Transparent
    }

    @Composable
    fun getBackgroundBrush(): Brush = when (this) {
        OPAQUE -> SolidColor(Color.Transparent)
        GRADIENT -> Brush.verticalGradient(
            0f to MaterialTheme.colors.background.copy(alpha = 0F),
            1f to MaterialTheme.colors.background,
        )
    }
}

val BottomAppBarMinHeight = 56.dp

@AccorPreviews
@Composable
private fun OpaquePreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorBottomAppBar(
                mode = AccorBottomAppBarMode.Button(
                    text = "Suivant",
                    testTagComponent = "next",
                    onClick = {},
                )
            )
            AccorBottomAppBar(
                mode = AccorBottomAppBarMode.Custom {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AccorIcon(
                            imageVector = Icons.Filled.Warning,
                            contentDescription = null,
                            tint = MaterialTheme.colors.onSurface,
                            testTagComponent = "",
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        AccorText(
                            text = AccorTextValue.String("Custom"),
                            style = AccorTextStyle.Body1(),
                            testTagComponent = "",
                        )
                    }
                }
            )
        }
    }
}

@AccorPreviews
@Composable
private fun GradientPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(Color.Black)) {
            AccorBottomAppBar(
                mode = AccorBottomAppBarMode.Button(
                    text = "Suivant",
                    testTagComponent = "next",
                    isFullWidth = false,
                    onClick = {},
                ),
                backgroundMode = AccorBottomAppBarBackgroundMode.GRADIENT,
            )
        }
    }
}
