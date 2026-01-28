package com.example.shorts.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.shorts.data.model.ShortVideo
import com.example.shorts.data.repository.ShortsRepositoryImpl
import com.example.shorts.domain.repository.ShortsRepository
import com.example.shorts.presentation.components.VideoPlayerController
import com.example.shorts.presentation.state.ShortsScreenState
import com.example.shorts.presentation.state.VideoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ShortsViewModel(
    private val repository: ShortsRepository = ShortsRepositoryImpl()
) : ViewModel() {
    
    private val _screenState = MutableStateFlow(ShortsScreenState())
    val screenState: StateFlow<ShortsScreenState> = _screenState.asStateFlow()

    private val _videoStates = MutableStateFlow<Map<Int, VideoUiState>>(emptyMap())
    val videoStates: StateFlow<Map<Int, VideoUiState>> = _videoStates.asStateFlow()

    private val videoControllers = mutableMapOf<Int, VideoPlayerController>()
    
    val videos: List<ShortVideo> = repository.getShortVideos()
    val videoCount: Int = repository.getVideoCount()

    fun getVideoAtIndex(index: Int): ShortVideo {
        val actualIndex = index.mod(videoCount)
        return videos[actualIndex]
    }

    fun getVideoState(pageIndex: Int): VideoUiState {
        return _videoStates.value[pageIndex] ?: VideoUiState()
    }

    private fun updateVideoState(pageIndex: Int, update: (VideoUiState) -> VideoUiState) {
        _videoStates.update { currentMap ->
            val currentState = currentMap[pageIndex] ?: VideoUiState()
            currentMap + (pageIndex to update(currentState))
        }
    }

    fun registerController(pageIndex: Int, controller: VideoPlayerController) {
        videoControllers[pageIndex] = controller
    }

    fun toggleLike(pageIndex: Int) {
        updateVideoState(pageIndex) { it.copy(isLiked = !it.isLiked) }
    }

    fun setLiked(pageIndex: Int, liked: Boolean) {
        updateVideoState(pageIndex) { it.copy(isLiked = liked) }
    }

    fun togglePause(pageIndex: Int) {
        updateVideoState(pageIndex) { it.copy(isPaused = !it.isPaused) }
    }
    fun setPaused(pageIndex: Int, paused: Boolean) {
        updateVideoState(pageIndex) { it.copy(isPaused = paused) }
    }

    fun updateProgress(pageIndex: Int, progress: Float) {
        updateVideoState(pageIndex) { it.copy(progress = progress) }
    }

    fun showHeartAnimation(pageIndex: Int) {
        updateVideoState(pageIndex) { it.copy(showHeartAnimation = true) }
    }

    fun hideHeartAnimation(pageIndex: Int) {
        updateVideoState(pageIndex) { it.copy(showHeartAnimation = false) }
    }
    fun onDoubleTap(pageIndex: Int) {
        setLiked(pageIndex, true)
        showHeartAnimation(pageIndex)
    }

    fun onSeekStart(pageIndex: Int) {
        updateVideoState(pageIndex) { it.copy(isSeeking = true) }
    }

    fun onSeekChange(pageIndex: Int, progress: Float) {
        updateVideoState(pageIndex) { it.copy(progress = progress) }
    }

    fun onSeekEnd(pageIndex: Int, progress: Float) {
        videoControllers[pageIndex]?.seekTo(progress)
        updateVideoState(pageIndex) { 
            it.copy(
                isSeeking = false,
                progress = progress
            )
        }
    }

    fun onPageChanged(pageIndex: Int) {
        _screenState.update { it.copy(currentPageIndex = pageIndex) }
        // Reset pause state for non-current pages
        _videoStates.value.keys.forEach { index ->
            if (index != pageIndex) {
                setPaused(index, false)
            }
        }
    }
}
