@file:Suppress("MagicNumber")

package com.accor.designsystem.compose.modifier.placeholder

import androidx.annotation.FloatRange
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Transition
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.rememberTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.toRect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.node.Ref
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.debugInspectorInfo
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.LayoutDirection.Ltr
import androidx.compose.ui.unit.LayoutDirection.Rtl
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.util.lerp
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import kotlin.math.max

@Suppress("UnnecessaryComposedModifier")
fun Modifier.accorPlaceholder(
    isVisible: Boolean,
    mode: AccorPlaceholderMode = AccorPlaceholderMode.Default(),
): Modifier = composed {
    Modifier
        .onlyIf(isVisible) {
            widthIn(min = mode.width)
                .placeholder(
                    visible = isVisible,
                    color = MaterialTheme.colors.onBackground.copy(0.2F).compositeOver(MaterialTheme.colors.background),
                    padding = mode.padding,
                    horizontalAlignment = mode.horizontalAlignment,
                    width = mode.width,
                    shape = mode.shape,
                    highlight = shimmer(),
                    placeholderFadeTransitionSpec = { spring() },
                    contentFadeTransitionSpec = { spring() },
                )
        }
}

sealed class AccorPlaceholderMode(
    open val width: Dp,
    open val padding: PaddingValues,
    open val horizontalAlignment: Alignment.Horizontal,
    open val shape: Shape,
) {

    data class Default(
        override val width: Dp = Dp.Unspecified,
        override val padding: PaddingValues = PaddingValues(),
        override val horizontalAlignment: Alignment.Horizontal = Alignment.Start,
        override val shape: Shape = AccorShapes.placeholderSmall,
    ) : AccorPlaceholderMode(
        width = width,
        padding = padding,
        horizontalAlignment = horizontalAlignment,
        shape = shape,
    )

    data class Text(
        override val width: Dp = Dp.Unspecified,
        override val padding: PaddingValues = PaddingValues(vertical = 2.dp),
        override val horizontalAlignment: Alignment.Horizontal = Alignment.Start,
        override val shape: Shape = AccorShapes.placeholderRound,
    ) : AccorPlaceholderMode(
        width = width,
        padding = padding,
        horizontalAlignment = horizontalAlignment,
        shape = shape,
    )

    data class Button(
        override val width: Dp = Dp.Unspecified,
        override val padding: PaddingValues = PaddingValues(vertical = 3.dp),
        override val horizontalAlignment: Alignment.Horizontal = Alignment.Start,
        override val shape: Shape = AccorShapes.placeholderRound,
    ) : AccorPlaceholderMode(
        width = width,
        padding = padding,
        horizontalAlignment = horizontalAlignment,
        shape = shape,
    )
}

@AccorPreviews
@Composable
private fun Preview() {
    @Composable
    fun RowScope.Column(
        modifier: Modifier = Modifier,
        hasPlaceholder: Boolean,
    ) {
        Column(modifier = modifier.weight(1F)) {
            Spacer(
                modifier = Modifier
                    .accorPlaceholder(
                        isVisible = hasPlaceholder,
                        mode = AccorPlaceholderMode.Default(
                            shape = AccorShapes.large,
                            padding = PaddingValues(vertical = 2.dp),
                            width = 100.dp,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ),
                    )
                    .accorFillMaxWidth()
                    .height(24.dp)
                    .background(Color.Red),
            )
            Spacer(
                modifier = Modifier
                    .accorPlaceholder(isVisible = hasPlaceholder)
                    .accorFillMaxWidth()
                    .height(24.dp)
                    .background(Color.Blue),
            )
            AccorText(
                modifier = Modifier
                    .accorPlaceholder(
                        isVisible = hasPlaceholder,
                        mode = AccorPlaceholderMode.Text(
                            width = 100.dp,
                            horizontalAlignment = Alignment.Start,
                        )
                    )
                    .accorFillMaxWidth()
                    .background(Color.Green),
                text = AccorTextValue.String("Text", textAlign = TextAlign.End),
                style = AccorTextStyle.CtaLink(),
                testTagComponent = "",
            )
        }
    }

    AccorTheme {
        Row(
            modifier = Modifier.accorFillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(hasPlaceholder = false)
            Column(hasPlaceholder = true)
        }
    }
}

/**
 * Creates a [PlaceholderHighlight] which 'shimmers', using a default color.
 *
 * The highlight starts at the top-start, and then grows to the bottom-end during the animation.
 * During that time it is also faded in, from 0f..progressForMaxAlpha, and then faded out from
 * progressForMaxAlpha..1f.
 *
 * @param animationSpec the [AnimationSpec] to configure the animation.
 * @param progressForMaxAlpha The progress where the shimmer should be at it's peak opacity.
 * Defaults to 0.6f.
 */
@Composable
private fun shimmer(
    @FloatRange(from = 0.0, to = 1.0)
    progressForMaxAlpha: Float = 0.6f,
): PlaceholderHighlight = Shimmer(
    highlightColor = MaterialTheme.colors.surface.copy(alpha = 0.75F),
    animationSpec = infiniteRepeatable(
        animation = tween(durationMillis = 1700, delayMillis = 200),
        repeatMode = RepeatMode.Restart
    ),
    progressForMaxAlpha = progressForMaxAlpha,
)

private data class Shimmer(
    private val highlightColor: Color,
    override val animationSpec: InfiniteRepeatableSpec<Float>,
    private val progressForMaxAlpha: Float = 0.6f,
) : PlaceholderHighlight {

    override fun brush(
        progress: Float,
        size: Size,
    ): Brush = Brush.radialGradient(
        colors = listOf(
            highlightColor.copy(alpha = 0f),
            highlightColor,
            highlightColor.copy(alpha = 0f),
        ),
        center = Offset(x = 0f, y = 0f),
        radius = (max(size.width, size.height) * progress * 2).coerceAtLeast(0.01f),
    )

    override fun alpha(progress: Float): Float = when {
        // From 0f...ProgressForOpaqueAlpha we animate from 0..1
        progress <= progressForMaxAlpha -> {
            lerp(
                start = 0f,
                stop = 1f,
                fraction = progress / progressForMaxAlpha
            )
        }
        // From ProgressForOpaqueAlpha..1f we animate from 1..0
        else -> {
            lerp(
                start = 1f,
                stop = 0f,
                fraction = (progress - progressForMaxAlpha) / (1f - progressForMaxAlpha)
            )
        }
    }
}

/**
 * A class which provides a brush to paint placeholder based on progress.
 */
@Stable
private interface PlaceholderHighlight {

    /**
     * The optional [AnimationSpec] to use when running the animation for this highlight.
     */
    val animationSpec: InfiniteRepeatableSpec<Float>?

    /**
     * Return a [Brush] to draw for the given [progress] and [size].
     *
     * @param progress the current animated progress in the range of 0f..1f.
     * @param size The size of the current layout to draw in.
     */
    fun brush(
        @FloatRange(from = 0.0, to = 1.0)
        progress: Float,
        size: Size,
    ): Brush

    /**
     * Return the desired alpha value used for drawing the [Brush] returned from [brush].
     *
     * @param progress the current animated progress in the range of 0f..1f.
     */
    @FloatRange(from = 0.0, to = 1.0)
    fun alpha(progress: Float): Float
}

/**
 * Draws some skeleton UI which is typically used whilst content is 'loading'.
 *
 * A version of this modifier which uses appropriate values for Material themed apps is available
 * in the 'Placeholder Material' library.
 *
 * You can provide a [PlaceholderHighlight] which runs an highlight animation on the placeholder.
 * The [shimmer] and [fade] implementations are provided for easy usage.
 *
 * A cross-fade transition will be applied to the content and placeholder UI when the [visible]
 * value changes. The transition can be customized via the [contentFadeTransitionSpec] and
 * [placeholderFadeTransitionSpec] parameters.
 *
 * You can find more information on the pattern at the Material Theming
 * [Placeholder UI](https://material.io/design/communication/launch-screen.html#placeholder-ui)
 * guidelines.
 *
 * @sample com.google.accompanist.sample.placeholder.DocSample_Foundation_Placeholder
 *
 * @param visible whether the placeholder should be visible or not.
 * @param color the color used to draw the placeholder UI.
 * @param shape desired shape of the placeholder. Defaults to [RectangleShape].
 * @param highlight optional highlight animation.
 * @param placeholderFadeTransitionSpec The transition spec to use when fading the placeholder
 * on/off screen. The boolean parameter defined for the transition is [visible].
 * @param contentFadeTransitionSpec The transition spec to use when fading the content
 * on/off screen. The boolean parameter defined for the transition is [visible].
 */
@Suppress("LongParameterList", "LongMethod", "CyclomaticComplexMethod")
private fun Modifier.placeholder(
    visible: Boolean,
    color: Color,
    shape: Shape = RectangleShape,
    padding: PaddingValues = PaddingValues(),
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    width: Dp = Dp.Unspecified,
    highlight: PlaceholderHighlight? = null,
    placeholderFadeTransitionSpec: @Composable Transition.Segment<Boolean>.() -> FiniteAnimationSpec<Float> =
        { spring() },
    contentFadeTransitionSpec: @Composable Transition.Segment<Boolean>.() -> FiniteAnimationSpec<Float> = { spring() },
): Modifier = composed(
    inspectorInfo = debugInspectorInfo {
        name = "placeholder"
        value = visible
        properties["visible"] = visible
        properties["color"] = color
        properties["highlight"] = highlight
        properties["shape"] = shape
    }
) {
    val density = LocalDensity.current
    // Values used for caching purposes
    val lastSize = remember { Ref<Size>() }
    val lastLayoutDirection = remember { Ref<LayoutDirection>() }
    val lastOutline = remember { Ref<Outline>() }
    // The current highlight animation progress
    var highlightProgress: Float by remember { mutableFloatStateOf(0f) }
    // This is our crossfade transition
    val transitionState = remember { MutableTransitionState(visible) }.apply {
        targetState = visible
    }
    val transition = rememberTransition(transitionState, "placeholder_crossfade")
    val placeholderAlpha by transition.animateFloat(
        transitionSpec = placeholderFadeTransitionSpec,
        label = "placeholder_fade",
        targetValueByState = { placeholderVisible -> if (placeholderVisible) 1f else 0f }
    )
    val contentAlpha by transition.animateFloat(
        transitionSpec = contentFadeTransitionSpec,
        label = "content_fade",
        targetValueByState = { placeholderVisible -> if (placeholderVisible) 0f else 1f }
    )
    // Run the optional animation spec and update the progress if the placeholder is visible
    val animationSpec = highlight?.animationSpec
    if (animationSpec != null && (visible || placeholderAlpha >= 0.01f)) {
        val infiniteTransition = rememberInfiniteTransition()
        highlightProgress = infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = animationSpec,
        ).value
    }
    val paint = remember { Paint() }
    remember(color, shape, highlight) {
        drawWithContent {
            // Draw the composable content first
            if (contentAlpha in 0.01f..0.99f) {
                // If the content alpha is between 1% and 99%, draw it in a layer with
                // the alpha applied
                paint.alpha = contentAlpha
                withLayer(paint) {
                    with(this@drawWithContent) {
                        drawContent()
                    }
                }
            } else if (contentAlpha >= 0.99f) {
                // If the content alpha is > 99%, draw it with no alpha
                drawContent()
            }

            if (size.width <= 0F || size.height <= 0F) return@drawWithContent
            val leftPadding = density.run { padding.calculateLeftPadding(layoutDirection).toPx() }
                .coerceIn(0F, size.width)
            val topPadding = density.run { padding.calculateTopPadding().toPx() }
                .coerceIn(0F, size.height)
            val rightPadding = density.run { padding.calculateRightPadding(layoutDirection).toPx() }
                .coerceIn(0F, size.width - leftPadding)
            val bottomPadding = density.run { padding.calculateBottomPadding().toPx() }
                .coerceIn(0F, size.height - topPadding)

            inset(
                left = leftPadding,
                top = topPadding,
                right = rightPadding,
                bottom = bottomPadding,
            ) {
                val width = if (width.isSpecified && width >= 0.dp) {
                    size.width.coerceAtMost(density.run { width.toPx() })
                } else {
                    size.width
                }
                val insetLeft = when {
                    horizontalAlignment == Alignment.CenterHorizontally -> (size.width - width) / 2F
                    horizontalAlignment == Alignment.End && layoutDirection == Ltr -> size.width - width
                    horizontalAlignment == Alignment.End && layoutDirection == Rtl -> 0F
                    horizontalAlignment == Alignment.Start && layoutDirection == Ltr -> 0F
                    horizontalAlignment == Alignment.Start && layoutDirection == Rtl -> size.width - width
                    else -> 0F
                }.coerceAtLeast(0F)

                inset(
                    left = insetLeft,
                    top = 0F,
                    right = 0F,
                    bottom = 0F,
                ) {
                    if (placeholderAlpha in 0.01f..0.99f) {
                        // If the placeholder alpha is between 1% and 99%, draw it in a layer with
                        // the alpha applied
                        paint.alpha = placeholderAlpha
                        withLayer(paint) {
                            lastOutline.value = drawPlaceholder(
                                shape = shape,
                                color = color,
                                width = width,
                                highlight = highlight,
                                progress = highlightProgress,
                                lastOutline = lastOutline.value,
                                lastLayoutDirection = lastLayoutDirection.value,
                                lastSize = lastSize.value,
                            )
                        }
                    } else if (placeholderAlpha >= 0.99f) {
                        // If the placeholder alpha is > 99%, draw it with no alpha
                        lastOutline.value = drawPlaceholder(
                            shape = shape,
                            color = color,
                            width = width,
                            highlight = highlight,
                            progress = highlightProgress,
                            lastOutline = lastOutline.value,
                            lastLayoutDirection = lastLayoutDirection.value,
                            lastSize = lastSize.value,
                        )
                    }
                }
                // Keep track of the last size & layout direction
                lastSize.value = size
                lastLayoutDirection.value = layoutDirection
            }
        }
    }
}

@Suppress("LongParameterList")
private fun DrawScope.drawPlaceholder(
    shape: Shape,
    color: Color,
    width: Float,
    highlight: PlaceholderHighlight?,
    progress: Float,
    lastOutline: Outline?,
    lastLayoutDirection: LayoutDirection?,
    lastSize: Size?,
): Outline? {
    val width = size.width.coerceAtMost(width)
    val size = size.copy(width = width)
    // shortcut to avoid Outline calculation and allocation
    if (shape === RectangleShape) {
        // Draw the initial background color
        drawRect(size = size, color = color)

        if (highlight != null) {
            drawRect(
                size = size,
                brush = highlight.brush(progress, size),
                alpha = highlight.alpha(progress),
            )
        }
        // We didn't create an outline so return null
        return null
    }
    // Otherwise we need to create an outline from the shape
    val outline = lastOutline.takeIf {
        size == lastSize && layoutDirection == lastLayoutDirection
    } ?: shape.createOutline(size, layoutDirection, this)
    // Draw the placeholder color
    drawOutline(outline = outline, color = color)

    if (highlight != null) {
        drawOutline(
            outline = outline,
            brush = highlight.brush(progress, size),
            alpha = highlight.alpha(progress),
        )
    }
    // Return the outline we used
    return outline
}

private inline fun DrawScope.withLayer(
    paint: Paint,
    drawBlock: DrawScope.() -> Unit,
) = drawIntoCanvas { canvas ->
    canvas.saveLayer(size.toRect(), paint)
    drawBlock()
    canvas.restore()
}
