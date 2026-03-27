@file:Suppress("BadComposeImport")

package com.accor.designsystem.compose.video

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.video.AccorVideoPlayerState.RepeatMode

@Composable
fun BackgroundVideo(
    modifier: Modifier = Modifier,
    mediaItem: AccorVideoPlayerMediaItem,
    firstFrame: AccorVideoPlayerFirstFrame?,
    isPlaying: Boolean = true,
) {
    val state = rememberAccorVideoPlayerState(
        mediaItem = mediaItem,
        firstFrame = firstFrame,
        areControlsEnabled = false,
        shouldPlayWhenReady = true,
        repeatMode = RepeatMode.REPEAT_ALL,
    )

    LaunchedEffect(isPlaying) {
        if (isPlaying) state.play() else state.pause()
    }

    AccorVideoPlayer(
        modifier = modifier.accorFillMaxSize(),
        state = state,
        contentScale = ContentScale.Crop,
    )
}
