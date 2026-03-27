package com.accor.designsystem.compose.modifier.sharedelement

import androidx.compose.animation.BoundsTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SharedTransitionDefaults
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.graphics.shapes.RoundedPolygon
import androidx.graphics.shapes.rectangle

@Suppress("LongParameterList")
fun Modifier.accorSharedBoundsSource(
    sharedBoundsName: String,
    sourceExit: ExitTransition = fadeOut(),
    sourceEnter: EnterTransition = fadeIn(),
    boundsTransform: BoundsTransform = SharedTransitionDefaults.BoundsTransform,
    resizeMode: SharedTransitionScope.ResizeMode = SharedTransitionScope.ResizeMode.RemeasureToBounds,
    sourceShape: RoundedPolygon = RoundedPolygon.rectangle().normalized(),
    destinationShape: RoundedPolygon = RoundedPolygon.rectangle().normalized(),
    renderInOverlayDuringTransition: Boolean = true,
    keepChildrenSizePlacement: Boolean = true,
    placeHolderSize: SharedTransitionScope.PlaceholderSize = SharedTransitionScope.PlaceholderSize.ContentSize,
    zIndexInOverlay: Float = 0f,
) = this

// accorSharedBounds(
//     sharedBoundsName = sharedBoundsName,
//     enter = sourceEnter,
//     exit = sourceExit,
//     boundsTransform = boundsTransform,
//     resizeMode = resizeMode,
//     sourceShape = sourceShape,
//     destinationShape = destinationShape,
//     renderInOverlayDuringTransition = renderInOverlayDuringTransition,
//     keepChildrenSizePlacement = keepChildrenSizePlacement,
//     placeHolderSize = placeHolderSize,
//     zIndexInOverlay = zIndexInOverlay,
// )
@Suppress("LongParameterList")
fun Modifier.accorSharedBoundsDestination(
    sharedBoundsName: String,
    destinationEnter: EnterTransition = fadeIn(),
    destinationExit: ExitTransition = fadeOut(),
    boundsTransform: BoundsTransform = SharedTransitionDefaults.BoundsTransform,
    resizeMode: SharedTransitionScope.ResizeMode = SharedTransitionScope.ResizeMode.RemeasureToBounds,
    sourceShape: RoundedPolygon = RoundedPolygon.rectangle().normalized(),
    destinationShape: RoundedPolygon = RoundedPolygon.rectangle().normalized(),
    renderInOverlayDuringTransition: Boolean = true,
    keepChildrenSizePlacement: Boolean = true,
    placeHolderSize: SharedTransitionScope.PlaceholderSize = SharedTransitionScope.PlaceholderSize.ContentSize,
    zIndexInOverlay: Float = 0f,
) = this

// accorSharedBounds(
//     sharedBoundsName = sharedBoundsName,
//     enter = destinationEnter,
//     exit = destinationExit,
//     boundsTransform = boundsTransform,
//     resizeMode = resizeMode,
//     sourceShape = sourceShape,
//     destinationShape = destinationShape,
//     renderInOverlayDuringTransition = renderInOverlayDuringTransition,
//     keepChildrenSizePlacement = keepChildrenSizePlacement,
//     placeHolderSize = placeHolderSize,
//     zIndexInOverlay = zIndexInOverlay,
// )
@Suppress("LongParameterList")
fun Modifier.accorSharedElement(
    sharedBoundsName: String,
    //    boundsTransform: BoundsTransform = BoundsTransform { _, _ ->
    //        spring(stiffness = Spring.StiffnessMediumLow, visibilityThreshold = Rect.VisibilityThreshold)
    //    },
    //    placeHolderSize: SharedTransitionScope.PlaceholderSize = SharedTransitionScope.PlaceholderSize.ContentSize,
    renderInOverlayDuringTransition: Boolean = true,
    zIndexInOverlay: Float = 0f,
    clipInOverlayDuringTransitionShape: Shape? = null,
) = this
//    composed {
//    val sharedTransitionScope = LocalSharedTransitionScope.current
//    val animatedVisibilityScope = LocalAnimatedVisibilityScope.current
//
//    if (sharedTransitionScope != null && animatedVisibilityScope != null) {
//        with(sharedTransitionScope) {
//            sharedElement(
//                state = rememberSharedContentState(sharedBoundsName),
//                animatedVisibilityScope = animatedVisibilityScope,
//                boundsTransform = boundsTransform,
//                placeHolderSize = placeHolderSize,
//                renderInOverlayDuringTransition = renderInOverlayDuringTransition,
//                zIndexInOverlay = zIndexInOverlay,
//                clipInOverlayDuringTransition = clipInOverlayDuringTransitionShape?.let {
//                    OverlayClip(it)
//                } ?: object : SharedTransitionScope.OverlayClip {
//                    override fun getClipPath(
//                        state: SharedTransitionScope.SharedContentState,
//                        bounds: Rect,
//                        layoutDirection: LayoutDirection,
//                        density: Density,
//                    ): Path? = state.parentSharedContentState?.clipPathInOverlay
//                },
//            )
//        }
//    } else {
//        this
//    }
// }
// @Suppress("LongParameterList")
// private fun Modifier.accorSharedBounds(
//     sharedBoundsName: String,
//     enter: EnterTransition = fadeIn(),
//     exit: ExitTransition = fadeOut(),
//     boundsTransform: BoundsTransform = SharedTransitionDefaults.BoundsTransform,
//     resizeMode: SharedTransitionScope.ResizeMode = SharedTransitionScope.ResizeMode.RemeasureToBounds,
//     sourceShape: RoundedPolygon = RoundedPolygon.rectangle().normalized(),
//     destinationShape: RoundedPolygon = RoundedPolygon.rectangle().normalized(),
//     renderInOverlayDuringTransition: Boolean = true,
//     keepChildrenSizePlacement: Boolean = true,
//     placeHolderSize: SharedTransitionScope.PlaceholderSize = SharedTransitionScope.PlaceholderSize.ContentSize,
//     zIndexInOverlay: Float = 0f,
// ) = composed {
//     val sharedTransitionScope = LocalSharedTransitionScope.current
//     val animatedVisibilityScope = LocalAnimatedVisibilityScope.current
//
//     if (sharedTransitionScope != null && animatedVisibilityScope != null) {
//         with(sharedTransitionScope) {
//             val morph = remember { Morph(sourceShape, destinationShape) }
//             val animatedProgress = animatedVisibilityScope.transition.animateFloat {
//                 when (it) {
//                     EnterExitState.PreEnter -> 1F
//                     EnterExitState.Visible -> 0F
//                     EnterExitState.PostExit -> 1F
//                 }
//             }
//             val morphClip = MorphOverlayClip(morph = morph) { animatedProgress.value }
//             val modifier = if (keepChildrenSizePlacement) {
//                 Modifier
//                     .skipToLookaheadSize()
//                     .skipToLookaheadPosition()
//             } else {
//                 Modifier
//             }
//
//             sharedBounds(
//                 sharedContentState = rememberSharedContentState(sharedBoundsName),
//                 animatedVisibilityScope = animatedVisibilityScope,
//                 enter = enter,
//                 exit = exit,
//                 boundsTransform = boundsTransform,
//                 resizeMode = resizeMode,
//                 clipInOverlayDuringTransition = morphClip,
//                 renderInOverlayDuringTransition = renderInOverlayDuringTransition,
//                 placeholderSize = placeHolderSize,
//                 zIndexInOverlay = zIndexInOverlay,
//             ).then(modifier)
//         }
//     } else {
//         this
//     }
// }
//
// private class MorphOverlayClip(
//     val morph: Morph,
//     private val animatedProgress: () -> Float,
// ) : OverlayClip {
//
//     private val matrix = Matrix()
//
//     override fun getClipPath(
//         sharedContentState: SharedTransitionScope.SharedContentState,
//         bounds: Rect,
//         layoutDirection: LayoutDirection,
//         density: Density,
//     ): Path {
//         matrix.reset()
//         val max = max(bounds.width, bounds.height)
//         matrix.scale(max, max)
//         val path = morph.toPath(progress = animatedProgress()).asComposePath()
//         path.transform(matrix)
//         path.translate(bounds.center + Offset(x = -max / 2F, y = -max / 2F))
//         return path
//     }
// }
