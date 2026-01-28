package com.example.shorts.presentation.state

data class VideoUiState(
    val isLiked: Boolean = false,
    val isPaused: Boolean = false,
    val progress: Float = 0f,
    val showHeartAnimation: Boolean = false,
    val isSeeking: Boolean = false
)

data class ShortsScreenState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentPageIndex: Int = 0
)
