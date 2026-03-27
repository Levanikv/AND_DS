package com.accor.designsystem.compose.modifier.zoomable

import androidx.annotation.FloatRange
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.layout
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import kotlinx.coroutines.launch

/**
 * A zoomable Modifier that can handle zoom in and out with drag support.
 *
 * @param state the state object to be used to observe the [ZoomableState].
 * @param enable enable or disable the zoomable Modifier.
 * @param doubleTapScale a function called on double tap gesture, will scale to returned value.
 * @param parentWidth the width of the parent.
 * @param parentHeight the width of the parent.
 */
@OptIn(ExperimentalFoundationApi::class)
fun Modifier.accorZoomable(
    state: ZoomableState,
    enable: Boolean = true,
    doubleTapScale: () -> Float = { state.maxScale - state.minScale },
    parentWidth: Int,
    parentHeight: Int,
): Modifier = composed {
    val scope = rememberCoroutineScope()
    var childWidth by remember { mutableIntStateOf(0) }
    var childHeight by remember { mutableIntStateOf(0) }
    val transformableState = rememberTransformableState { zoomChange, panChange, _ ->
        if (enable) {
            scope.launch {
                state.onZoomChange(zoomChange)
                state.drag(panChange)
            }
        }
    }

    LaunchedEffect(childHeight, childWidth, state.scale) {
        val maxX = (childWidth * state.scale - parentWidth).coerceAtLeast(0F) / 2F
        val maxY = (childHeight * state.scale - parentHeight).coerceAtLeast(0F) / 2F
        state.updateBounds(maxX, maxY)
    }

    this
        .pointerInput(Unit) {
            if (enable) {
                detectTapGestures(
                    onDoubleTap = {
                        with(doubleTapScale()) {
                            scope.launch {
                                state.animateScaleTo(if (state.scale < this@with) this@with else state.minScale)
                            }
                        }
                    },
                )
            }
        }
        .transformable(state = transformableState, canPan = { state.scale != state.minScale })
        .layout { measurable, constraints ->
            val placeable = measurable.measure(constraints = constraints)
            childHeight = placeable.height
            childWidth = placeable.width
            layout(
                width = constraints.maxWidth,
                height = constraints.maxHeight
            ) {
                placeable.placeRelativeWithLayer(
                    (constraints.maxWidth - placeable.width) / 2,
                    (constraints.maxHeight - placeable.height) / 2
                ) {
                    scaleX = state.scale
                    scaleY = state.scale
                    translationX = state.translateX
                    translationY = state.translateY
                }
            }
        }
}

/**
 * Create a [ZoomableState] that is remembered across compositions.
 *
 * Changes to the provided values for [minScale] and [maxScale] will **not** result
 * in the state being recreated or changed in any way if it has already been created.
 *
 * @param minScale the minimum scale value for [ZoomableState.minScale]
 * @param maxScale the maximum scale value for [ZoomableState.maxScale]
 */
@Composable
fun rememberZoomableState(
    @FloatRange(from = 0.0)
    minScale: Float = 1f,
    @FloatRange(from = 0.0)
    maxScale: Float = 3F,
): ZoomableState = rememberSaveable(saver = ZoomableState.Saver) {
    ZoomableState(minScale = minScale, maxScale = maxScale)
}

/**
 * A state object that can be hoisted to observe scale and translate for zoomable Modifier.
 *
 * In most cases, this will be created via [rememberZoomableState].
 *
 * @param minScale the minimum scale value for [ZoomableState.minScale]
 * @param maxScale the maximum scale value for [ZoomableState.maxScale]
 * @param initialTranslateX the initial translateX value for [ZoomableState.translateX]
 * @param initialTranslateY the initial translateY value for [ZoomableState.translateY]
 * @param initialScale the initial scale value for [ZoomableState.scale]
 */
@Stable
class ZoomableState(
    @FloatRange(from = 0.0)
    val minScale: Float = 1f,
    @FloatRange(from = 0.0)
    val maxScale: Float = Float.MAX_VALUE,
    @FloatRange(from = 0.0)
    initialTranslateX: Float = 0f,
    @FloatRange(from = 0.0)
    initialTranslateY: Float = 0f,
    @FloatRange(from = 0.0)
    initialScale: Float = minScale,
) {

    private val _translateY = Animatable(initialTranslateY)
    private val _translateX = Animatable(initialTranslateX)
    private val _scale = Animatable(initialScale)

    init {
        require(minScale < maxScale) { "minScale must be < maxScale" }
    }

    /**
     * The current scale value for [ZoomableState]
     */
    @get:FloatRange(from = 0.0)
    val scale: Float
        get() = _scale.value

    /**
     * The current translateY value for [ZoomableState]
     */
    @get:FloatRange(from = 0.0)
    val translateY: Float
        get() = _translateY.value

    /**
     * The current translateX value for [ZoomableState]
     */
    @get:FloatRange(from = 0.0)
    val translateX: Float
        get() = _translateX.value

    /**
     * If this [ZoomableState] is zoomed
     */
    val isZoomed: Boolean
        get() = scale > minScale

    /**
     * Animates scale to given [scale]
     */
    suspend fun animateScaleTo(
        scale: Float,
        animationSpec: AnimationSpec<Float> = spring(),
        initialVelocity: Float = 0f,
    ) {
        _scale.accorAnimateTo(
            targetValue = scale.coerceIn(minimumValue = minScale, maximumValue = maxScale),
            animationSpec = animationSpec,
            initialVelocity = initialVelocity,
        )
    }

    internal suspend fun drag(dragDistance: Offset) {
        _translateY.snapTo((_translateY.value + dragDistance.y))
        _translateX.snapTo((_translateX.value + dragDistance.x))
    }

    internal fun updateBounds(maxX: Float, maxY: Float) {
        _translateY.updateBounds(-maxY, maxY)
        _translateX.updateBounds(-maxX, maxX)
    }

    internal suspend fun onZoomChange(zoomChange: Float) = snapScaleTo(scale * zoomChange)

    private suspend fun snapScaleTo(scale: Float) {
        _scale.snapTo(scale.coerceIn(minimumValue = minScale, maximumValue = maxScale))
    }

    override fun toString(): String = "ZoomableState(" +
        "minScale=$minScale, " +
        "maxScale=$maxScale, " +
        "translateY=$translateY" +
        "translateX=$translateX" +
        "scale=$scale" +
        ")"

    companion object {

        /**
         * The default [Saver] implementation for [ZoomableState].
         */
        val Saver: Saver<ZoomableState, *> = listSaver(
            save = {
                listOf(
                    it.translateX,
                    it.translateY,
                    it.scale,
                    it.minScale,
                    it.maxScale,
                )
            },
            restore = {
                ZoomableState(
                    initialTranslateX = it[0],
                    initialTranslateY = it[1],
                    initialScale = it[2],
                    minScale = it[3],
                    maxScale = it[4],
                )
            }
        )
    }
}
