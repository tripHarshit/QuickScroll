package com.example.shorts.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shorts.presentation.state.VideoUiState
import com.example.shorts.presentation.viewmodel.ShortsViewModel

@Composable
fun ShortsScreen(
    viewModel: ShortsViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val infinitePageCount = Int.MAX_VALUE
    val startIndex = infinitePageCount / 2
    
    val pagerState = rememberPagerState(
        initialPage = startIndex,
        pageCount = { infinitePageCount }
    )
    

    val currentPage by remember { derivedStateOf { pagerState.settledPage } }

    val videoStates by viewModel.videoStates.collectAsState()

    LaunchedEffect(currentPage) {
        viewModel.onPageChanged(currentPage)
    }
    
    Box(modifier = modifier.fillMaxSize()) {
        VerticalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            beyondViewportPageCount = 1
        ) { page ->
            val shortVideo = viewModel.getVideoAtIndex(page)
            val isCurrentPage = page == currentPage
            val uiState = videoStates[page] ?: VideoUiState()
            
            ShortVideoPage(
                shortVideo = shortVideo,
                isCurrentPage = isCurrentPage,
                uiState = uiState,
                onTogglePause = { viewModel.togglePause(page) },
                onDoubleTap = { viewModel.onDoubleTap(page) },
                onToggleLike = { viewModel.toggleLike(page) },
                onProgressUpdate = { progress -> viewModel.updateProgress(page, progress) },
                onHideHeartAnimation = { viewModel.hideHeartAnimation(page) },
                onSeekStart = { viewModel.onSeekStart(page) },
                onSeekChange = { progress -> viewModel.onSeekChange(page, progress) },
                onSeekEnd = { progress -> viewModel.onSeekEnd(page, progress) },
                onControllerReady = { controller -> viewModel.registerController(page, controller) }
            )
        }
    }
}
