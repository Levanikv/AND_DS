package com.accor.designsystem.compose.video

import android.content.ContentResolver
import android.content.res.Resources.NotFoundException
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Parcelable
import androidx.annotation.DrawableRes
import androidx.annotation.OptIn
import androidx.annotation.RawRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.Player.REPEAT_MODE_ALL
import androidx.media3.common.Player.REPEAT_MODE_OFF
import androidx.media3.common.Player.REPEAT_MODE_ONE
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.compose.PlayerSurface
import androidx.media3.ui.compose.material3.buttons.MuteButton
import androidx.media3.ui.compose.material3.buttons.PlayPauseButton
import androidx.media3.ui.compose.state.PresentationState
import androidx.media3.ui.compose.state.rememberPresentationState
import coil3.compose.rememberAsyncImagePainter
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.clickable.accorClickable
import com.accor.designsystem.compose.painter.coilPainter
import com.accor.designsystem.compose.slider.AccorSlider
import com.accor.designsystem.compose.slider.AccorSliderColorMode
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.compose.video.AccorVideoPlayerState.RepeatMode
import kotlinx.coroutines.delay
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable
import kotlin.math.roundToInt

@OptIn(UnstableApi::class)
@Composable
fun AccorVideoPlayer(
    modifier: Modifier = Modifier,
    state: AccorVideoPlayerState,
    contentScale: ContentScale = ContentScale.Fit,
    onIsPlayingChanged: (isPlaying: Boolean) -> Unit = {},
) {
    val context = LocalContext.current
    var player by remember { mutableStateOf<Player?>(null) }
    val presentationState = rememberPresentationState(player, false)
    var areControlsVisible by remember { mutableStateOf(state.areControlsEnabled) }
    var isControlSliderEnabled by rememberSaveable { mutableStateOf(false) }
    val listener = remember {
        object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                super.onIsPlayingChanged(isPlaying)
                if (state.areControlsEnabled) {
                    if (isPlaying) {
                        isControlSliderEnabled = true
                        areControlsVisible = false
                    } else {
                        areControlsVisible = true
                    }
                }
                onIsPlayingChanged(isPlaying)
            }

            override fun onVolumeChanged(volume: Float) {
                super.onVolumeChanged(volume)
                state.volume = volume
            }
        }
    }

    DisposableEffect(Unit) {
        player = ExoPlayer.Builder(context).build().apply {
            repeatMode = state.repeatMode.repeatMode
            playWhenReady = state.shouldPlayWhenReady || state.wasPlaying
            volume = state.volume
            addListener(listener)
        }
        onDispose {
            player?.apply {
                removeListener(listener)
                release()
                player = null
            }
        }
    }

    LifecycleStartEffect(Unit) {
        if (state.wasPlaying) {
            player?.play()
        }
        onStopOrDispose {
            player?.apply {
                state.currentPositionInMillis = currentPosition
                state.wasPlaying = isPlaying
                pause()
            }
        }
    }

    FirstFrame(
        modifier = modifier,
        state = state,
        shouldDisplayFirstFrame = player == null || presentationState.coverSurface,
        contentScale = contentScale,
    )

    player?.let { player ->
        Player(
            modifier = modifier,
            state = state,
            player = player,
            presentationState = presentationState,
            contentScale = contentScale,
            areControlsVisible = areControlsVisible,
            isControlSliderEnabled = isControlSliderEnabled,
            onControlSliderChanged = { isControlSliderEnabled = it },
            onControlVisiblityChanged = { areControlsVisible = it },
        )
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun Player(
    modifier: Modifier = Modifier,
    state: AccorVideoPlayerState,
    player: Player,
    presentationState: PresentationState,
    contentScale: ContentScale,
    areControlsVisible: Boolean,
    isControlSliderEnabled: Boolean,
    onControlSliderChanged: (Boolean) -> Unit,
    onControlVisiblityChanged: (Boolean) -> Unit,
) {
    val mediaItem = remember { state.getMediaItem() }

    LaunchedEffect(mediaItem) {
        player.setMediaItem(mediaItem, state.currentPositionInMillis)
        player.prepare()
    }

    LaunchedEffect(state.targetPlayingState) {
        when (state.targetPlayingState) {
            AccorVideoPlayerState.TargetPlayingState.PLAY -> {
                player.play()
                state.targetPlayingState = null
            }

            AccorVideoPlayerState.TargetPlayingState.PAUSE -> {
                player.pause()
                state.targetPlayingState = null
            }

            AccorVideoPlayerState.TargetPlayingState.STOP -> {
                player.pause()
                player.seekTo(0L)
                state.targetPlayingState = null
                onControlSliderChanged(false)
            }

            null -> {}
        }
    }

    LaunchedEffect(state.repeatMode, state.areControlsEnabled) {
        player.repeatMode = state.repeatMode.repeatMode
        if (!state.areControlsEnabled) onControlVisiblityChanged(false)
    }

    AccorTheme(isInDarkTheme = true) {
        BoxWithConstraints(modifier = modifier, contentAlignment = Alignment.Center) {
            val videoPlayerSize = presentationState.videoSizeDp.getVideoPlayerSize(
                density = LocalDensity.current,
                contentScale = contentScale,
                maxWidth = constraints.maxWidth,
                maxHeight = constraints.maxHeight,
            )
            val isPlayerReady = videoPlayerSize.isSpecified
            val shouldShowSurface = isPlayerReady && !presentationState.coverSurface

            PlayerSurface(
                modifier = Modifier
                    .requiredSize(videoPlayerSize)
                    .onlyIf(!shouldShowSurface) { graphicsLayer { alpha = 0F } }
                    .accorClickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { if (state.areControlsEnabled) onControlVisiblityChanged(!areControlsVisible) },
                    ),
                player = player,
            )
            AnimatedVisibility(
                visible = isPlayerReady && areControlsVisible,
                enter = fadeIn(),
                exit = fadeOut(),
            ) {
                Controls(
                    modifier = Modifier.size(videoPlayerSize),
                    player = player,
                    isControlSliderEnabled = isControlSliderEnabled,
                )
            }
        }
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun FirstFrame(
    modifier: Modifier = Modifier,
    state: AccorVideoPlayerState,
    shouldDisplayFirstFrame: Boolean,
    contentScale: ContentScale,
) {
    state
        .takeIf { shouldDisplayFirstFrame }
        ?.getFirstFrame()
        ?.let { firstFrame ->
            AccorImage(
                modifier = modifier,
                painter = firstFrame,
                contentDescription = null,
                alignment = Alignment.Center,
                contentScale = contentScale,
                testTagComponent = "firstFrame",
            )
        }
}

private fun Size?.getVideoPlayerSize(
    density: Density,
    contentScale: ContentScale,
    maxWidth: Int,
    maxHeight: Int,
): DpSize {
    val sourceWidth = this?.width
    val sourceHeight = this?.height

    return if (sourceWidth != null && sourceHeight != null) {
        val srcSizePx = Size(density.run { Dp(sourceWidth).toPx() }, density.run { Dp(sourceHeight).toPx() })
        val dstSizePx = Size(maxWidth.toFloat(), maxHeight.toFloat())
        val scaleFactor = contentScale.computeScaleFactor(srcSizePx, dstSizePx)
        val width = density.run { (srcSizePx.width * scaleFactor.scaleX).roundToInt().toDp() }
        val height = density.run { (srcSizePx.height * scaleFactor.scaleY).roundToInt().toDp() }
        DpSize(width, height)
    } else {
        DpSize.Unspecified
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun Controls(
    modifier: Modifier = Modifier,
    player: Player,
    isControlSliderEnabled: Boolean,
) {
    Box(modifier = modifier.background(Color.Black.copy(alpha = 0.3F))) {
        PlayPauseButton(
            modifier = Modifier
                .align(Alignment.Center)
                .size(56.dp)
                .background(color = Color.Black.copy(alpha = 0.2f), shape = CircleShape),
            player = player,
        )
        MuteButton(
            modifier = Modifier.align(Alignment.TopEnd),
            player = player,
        )
        if (isControlSliderEnabled) {
            ControlSlider(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 4.dp)
                    .align(Alignment.BottomCenter),
                player = player,
            )
        }
    }
}

@Composable
private fun ControlSlider(
    modifier: Modifier = Modifier,
    player: Player,
) {
    var value by remember { mutableLongStateOf(0L) }
    var wasPlaying by remember { mutableStateOf(false) }
    var isSliding by remember { mutableStateOf(false) }

    LaunchedEffect(player) {
        while (true) {
            if (player.isPlaying || !isSliding) {
                value = player.currentPosition
            }
            delay(SLIDER_ADVANCE_DELAY)
        }
    }

    AccorSlider(
        modifier = modifier,
        value = value,
        onValueChange = { position ->
            isSliding = true
            if (player.isPlaying) {
                wasPlaying = true
                player.pause()
            }
            value = position
        },
        onValueChangeFinished = {
            player.seekTo(value)
            if (wasPlaying) {
                wasPlaying = false
                player.play()
            }
            isSliding = false
        },
        valueRange = 0L..(player.duration.takeIf { it != C.TIME_UNSET } ?: 0L),
        colorMode = AccorSliderColorMode.ON_IMAGE,
        testTagComponent = "controls",
    )
}

@Composable
fun rememberAccorVideoPlayerState(
    mediaItem: AccorVideoPlayerMediaItem,
    firstFrame: AccorVideoPlayerFirstFrame? = null,
    areControlsEnabled: Boolean = true,
    shouldPlayWhenReady: Boolean = false,
    repeatMode: RepeatMode = RepeatMode.NO_REPEAT,
): AccorVideoPlayerState = rememberSaveable(mediaItem, firstFrame, saver = AccorVideoPlayerState.Saver) {
    AccorVideoPlayerState(
        mediaItem = mediaItem,
        firstFrame = firstFrame,
        areControlsEnabled = areControlsEnabled,
        shouldPlayWhenReady = shouldPlayWhenReady,
        repeatMode = repeatMode,
    )
}

@Stable
class AccorVideoPlayerState(
    internal val mediaItem: AccorVideoPlayerMediaItem,
    internal val firstFrame: AccorVideoPlayerFirstFrame?,
    areControlsEnabled: Boolean,
    shouldPlayWhenReady: Boolean,
    repeatMode: RepeatMode,
) {

    var areControlsEnabled by mutableStateOf(areControlsEnabled)
    var shouldPlayWhenReady by mutableStateOf(shouldPlayWhenReady)
    var repeatMode by mutableStateOf(repeatMode)
    var currentPositionInMillis by mutableLongStateOf(0L)
    internal var wasPlaying by mutableStateOf(false)
    internal var targetPlayingState: TargetPlayingState? by mutableStateOf(null)
    internal var volume by mutableFloatStateOf(1F)

    enum class TargetPlayingState {

        PLAY,
        PAUSE,
        STOP,
    }

    fun play() {
        currentPositionInMillis = 0L
        wasPlaying = false
        targetPlayingState = TargetPlayingState.PLAY
    }

    fun pause() {
        wasPlaying = false
        targetPlayingState = TargetPlayingState.PAUSE
    }

    fun stop() {
        currentPositionInMillis = 0L
        wasPlaying = false
        targetPlayingState = TargetPlayingState.STOP
    }

    fun getMediaItem(): MediaItem = when (mediaItem) {
        is AccorVideoPlayerMediaItem.Raw -> MediaItem.fromUri(
            Uri.Builder().scheme(ContentResolver.SCHEME_ANDROID_RESOURCE).path(mediaItem.rawResId.toString()).build(),
        )

        is AccorVideoPlayerMediaItem.Url -> MediaItem.fromUri(mediaItem.url)
    }

    @Composable
    fun getFirstFrame(): Painter? = when (firstFrame) {
        is AccorVideoPlayerFirstFrame.Drawable -> {
            getFirstFrameDrawable(firstFrame.drawableResId)?.let { rememberAsyncImagePainter(it) }
        }

        is AccorVideoPlayerFirstFrame.Url -> coilPainter(imageUrl = firstFrame.url)
        null -> null
    }

    @Composable
    private fun getFirstFrameDrawable(
        @DrawableRes
        drawableResId: Int,
    ): Drawable? {
        val context = LocalContext.current
        return try {
            ContextCompat.getDrawable(context, drawableResId)
        } catch (_: NotFoundException) {
            null
        }
    }

    enum class RepeatMode(val repeatMode: @Player.RepeatMode Int) {

        NO_REPEAT(REPEAT_MODE_OFF),
        REPEAT_ONE(REPEAT_MODE_ONE),
        REPEAT_ALL(REPEAT_MODE_ALL),
    }

    companion object {

        internal val Saver: Saver<AccorVideoPlayerState, *> = listSaver(
            save = {
                listOf(
                    it.mediaItem,
                    it.firstFrame,
                    it.areControlsEnabled,
                    it.shouldPlayWhenReady,
                    it.repeatMode,
                    it.currentPositionInMillis,
                    it.wasPlaying,
                    it.volume,
                )
            },
            restore = {
                AccorVideoPlayerState(
                    mediaItem = it[0] as AccorVideoPlayerMediaItem,
                    firstFrame = it[1] as? AccorVideoPlayerFirstFrame,
                    areControlsEnabled = it[2] as Boolean,
                    shouldPlayWhenReady = it[3] as Boolean,
                    repeatMode = it[4] as RepeatMode,
                ).apply {
                    currentPositionInMillis = it[5] as Long
                    wasPlaying = it[6] as Boolean
                    volume = it[7] as Float
                }
            },
        )
    }
}

@Stable
@Serializable
sealed interface AccorVideoPlayerMediaItem : Parcelable {

    @Parcelize
    @Serializable
    data class Raw(
        @RawRes
        val rawResId: Int,
    ) : AccorVideoPlayerMediaItem

    @Parcelize
    @Serializable
    data class Url(
        val url: String,
    ) : AccorVideoPlayerMediaItem
}

@Stable
sealed interface AccorVideoPlayerFirstFrame : Parcelable {

    @Parcelize
    data class Drawable(
        @DrawableRes
        val drawableResId: Int,
    ) : AccorVideoPlayerFirstFrame

    @Parcelize
    data class Url(
        val url: String,
    ) : AccorVideoPlayerFirstFrame
}

private const val SLIDER_ADVANCE_DELAY = 50L

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        AccorVideoPlayer(
            state = rememberAccorVideoPlayerState(AccorVideoPlayerMediaItem.Url("sdf")),
        )
    }
}
