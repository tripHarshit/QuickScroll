package com.example.shorts.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shorts.data.model.ShortVideo
import com.example.shorts.presentation.theme.ShortsColors

@Composable
fun BoxScope.GradientOverlay() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(350.dp)
            .align(Alignment.BottomCenter)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color.Black.copy(alpha = 0.3f),
                        Color.Black.copy(alpha = 0.7f),
                        Color.Black.copy(alpha = 0.85f)
                    )
                )
            )
    )
}

@Composable
fun BoxScope.SideActionButtons(
    shortVideo: ShortVideo,
    isLiked: Boolean,
    onLikeClick: () -> Unit,
    onCommentClick: () -> Unit = {},
    onShareClick: () -> Unit = {},
    onMoreClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(end = 12.dp, bottom = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Like Button
        ActionButton(
            icon = if (isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            label = shortVideo.likes,
            tint = if (isLiked) ShortsColors.LikeRed else Color.White,
            onClick = onLikeClick
        )
        
        // Comment Button
        ActionButton(
            icon = Icons.Outlined.ChatBubbleOutline,
            label = shortVideo.comments,
            onClick = onCommentClick
        )
        
        // Share Button
        ActionButton(
            icon = Icons.Default.Share,
            label = shortVideo.shares,
            onClick = onShareClick
        )
        
        // More Options
        ActionButton(
            icon = Icons.Default.MoreVert,
            label = "",
            onClick = onMoreClick
        )
    }
}

@Composable
fun BoxScope.VideoInfoOverlay(shortVideo: ShortVideo) {
    Column(
        modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(start = 16.dp, bottom = 40.dp, end = 80.dp)
    ) {
        // Channel handle
        Text(
            text = shortVideo.channelHandle,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        
        Spacer(modifier = Modifier.height(10.dp))
        
        // Video description
        Text(
            text = shortVideo.description,
            color = Color.White,
            fontSize = 14.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 20.sp
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // Sound/Music info
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(4.dp))
                .background(ShortsColors.SemiTransparentWhite)
                .padding(horizontal = 8.dp, vertical = 6.dp)
        ) {
            Icon(
                imageVector = Icons.Default.MusicNote,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = shortVideo.soundName,
                color = Color.White,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.widthIn(max = 200.dp)
            )
        }
    }
}

@Composable
fun BoxScope.PauseOverlay(isPaused: Boolean) {
    if (isPaused) {
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .size(80.dp)
                .clip(CircleShape)
                .background(ShortsColors.SemiTransparentBlack),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Play",
                tint = Color.White,
                modifier = Modifier.size(50.dp)
            )
        }
    }
}


@Composable
fun BoxScope.HeartAnimationOverlay(showAnimation: Boolean) {
    AnimatedVisibility(
        visible = showAnimation,
        enter = scaleIn(
            initialScale = 0.5f,
            animationSpec = tween(durationMillis = 300)
        ),
        exit = fadeOut(
            animationSpec = tween(durationMillis = 400)
        ),
        modifier = Modifier.align(Alignment.Center)
    ) {
        Icon(
            imageVector = Icons.Filled.Favorite,
            contentDescription = "Liked",
            tint = ShortsColors.LikeRed,
            modifier = Modifier.size(120.dp)
        )
    }
}

@Composable
fun BoxScope.VideoProgressBar(
    progress: Float,
    isSeeking: Boolean = false,
    onSeekStart: () -> Unit = {},
    onSeekChange: (Float) -> Unit = {},
    onSeekEnd: (Float) -> Unit = {}
) {
    var barSize by remember { mutableStateOf(IntSize.Zero) }
    var seekProgress by remember { mutableFloatStateOf(progress) }
    
    // Update seekProgress when not seeking
    LaunchedEffect(progress, isSeeking) {
        if (!isSeeking) {
            seekProgress = progress
        }
    }
    
    val displayProgress = if (isSeeking) seekProgress else progress
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (isSeeking) 8.dp else 3.dp) // Expand when seeking
            .align(Alignment.BottomCenter)
            .onSizeChanged { barSize = it }
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    if (barSize.width > 0) {
                        val newProgress = (offset.x / barSize.width).coerceIn(0f, 1f)
                        onSeekStart()
                        seekProgress = newProgress
                        onSeekEnd(newProgress)
                    }
                }
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragStart = { offset ->
                        if (barSize.width > 0) {
                            val newProgress = (offset.x / barSize.width).coerceIn(0f, 1f)
                            seekProgress = newProgress
                            onSeekStart()
                            onSeekChange(newProgress)
                        }
                    },
                    onDragEnd = {
                        onSeekEnd(seekProgress)
                    },
                    onDragCancel = {
                        onSeekEnd(seekProgress)
                    },
                    onHorizontalDrag = { change, _ ->
                        change.consume()
                        if (barSize.width > 0) {
                            val newProgress = (change.position.x / barSize.width).coerceIn(0f, 1f)
                            seekProgress = newProgress
                            onSeekChange(newProgress)
                        }
                    }
                )
            }
    ) {
        // Background track
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ShortsColors.ProgressBackground)
        )
        // Progress indicator
        Box(
            modifier = Modifier
                .fillMaxWidth(displayProgress)
                .fillMaxHeight()
                .background(Color.White)
        )
        
        // Seek thumb indicator (visible when seeking)
        if (isSeeking && barSize.width > 0) {
            val thumbPosition = (displayProgress * barSize.width).toInt()
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(4.dp)
                    .offset { androidx.compose.ui.unit.IntOffset(thumbPosition - 2, 0) }
                    .background(Color.White)
            )
        }
    }
}

@Composable
fun BoxScope.SimpleVideoProgressBar(progress: Float) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(3.dp)
            .align(Alignment.BottomCenter)
    ) {
        // Background track
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ShortsColors.ProgressBackground)
        )
        // Progress indicator
        Box(
            modifier = Modifier
                .fillMaxWidth(progress)
                .fillMaxHeight()
                .background(Color.White)
        )
    }
}
