package com.example.shorts.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import com.example.shorts.data.model.ShortVideo
import com.example.shorts.presentation.components.*
import com.example.shorts.presentation.state.VideoUiState
import kotlinx.coroutines.delay

@Composable
fun ShortVideoPage(
    shortVideo: ShortVideo,
    isCurrentPage: Boolean,
    uiState: VideoUiState,
    onTogglePause: () -> Unit,
    onDoubleTap: () -> Unit,
    onToggleLike: () -> Unit,
    onProgressUpdate: (Float) -> Unit,
    onHideHeartAnimation: () -> Unit,
    onSeekStart: () -> Unit,
    onSeekChange: (Float) -> Unit,
    onSeekEnd: (Float) -> Unit,
    onControllerReady: (VideoPlayerController) -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(uiState.showHeartAnimation) {
        if (uiState.showHeartAnimation) {
            delay(800)
            onHideHeartAnimation()
        }
    }
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = { onTogglePause() },
                    onDoubleTap = { onDoubleTap() }
                )
            }
    ) {
        VideoPlayer(
            videoUrl = shortVideo.videoUrl,
            isPlaying = isCurrentPage && !uiState.isPaused,
            isSeeking = uiState.isSeeking,
            onProgressUpdate = onProgressUpdate,
            onControllerReady = onControllerReady,
            modifier = Modifier.fillMaxSize()
        )

        GradientOverlay()
        SideActionButtons(
            shortVideo = shortVideo,
            isLiked = uiState.isLiked,
            onLikeClick = onToggleLike
        )

        VideoInfoOverlay(shortVideo = shortVideo)

        if (!uiState.isSeeking) {
            PauseOverlay(isPaused = uiState.isPaused)
        }

        HeartAnimationOverlay(showAnimation = uiState.showHeartAnimation)

        VideoProgressBar(
            progress = uiState.progress,
            isSeeking = uiState.isSeeking,
            onSeekStart = onSeekStart,
            onSeekChange = onSeekChange,
            onSeekEnd = onSeekEnd
        )
    }
}
