/*
 * ============================================================================
 * YOUTUBE SHORTS CLONE - ExoPlayer Implementation (100% Reliable)
 * ============================================================================
 *
 * ADD THESE DEPENDENCIES TO build.gradle.kts (Module: app):
 * --------------------------------------------------------
 * implementation("androidx.media3:media3-exoplayer:1.2.1")
 * implementation("androidx.media3:media3-ui:1.2.1")
 * implementation("androidx.compose.material:material-icons-extended")
 *
 * ============================================================================
 */

package com.example.shorts

import android.net.Uri
import android.os.Bundle
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.OptIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import kotlinx.coroutines.delay

// ============================================================================
// DATA CLASSES
// ============================================================================

data class ShortVideo(
    val videoUrl: String,
    val channelName: String,
    val channelHandle: String,
    val description: String,
    val likes: String,
    val comments: String,
    val shares: String,
    val soundName: String
)

// ============================================================================
// SAMPLE DATA - 10 Real Working MP4 Video URLs
// These are free stock videos that work perfectly for demo
// ============================================================================

val sampleShorts = listOf(
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
        channelName = "Action Clips",
        channelHandle = "@ActionClips",
        description = "Epic fire scene 🔥 #action #movies #cinematic",
        likes = "2.1M",
        comments = "89K",
        shares = "150K",
        soundName = "Original Sound - Action"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
        channelName = "Movie Scenes",
        channelHandle = "@MovieScenes",
        description = "The great escape 🎬 #cinema #thriller #escape",
        likes = "1.8M",
        comments = "45K",
        shares = "92K",
        soundName = "Original Sound - Cinema"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4",
        channelName = "Fun Videos",
        channelHandle = "@FunVideos",
        description = "Having the best time! 🎉 #fun #party #vibes",
        likes = "3.2M",
        comments = "120K",
        shares = "234K",
        soundName = "Party Vibes"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4",
        channelName = "Car Lovers",
        channelHandle = "@CarLovers",
        description = "Ultimate joyride 🚗 #cars #drive #speed",
        likes = "4.5M",
        comments = "210K",
        shares = "380K",
        soundName = "Engine Sounds"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4",
        channelName = "Drama Central",
        channelHandle = "@DramaCentral",
        description = "When things get intense 😱 #drama #intense #wow",
        likes = "2.8M",
        comments = "95K",
        shares = "178K",
        soundName = "Dramatic Music"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
        channelName = "Blender Films",
        channelHandle = "@BlenderFoundation",
        description = "Big Buck Bunny 🐰 #animation #blender #art",
        likes = "5.2M",
        comments = "320K",
        shares = "450K",
        soundName = "Big Buck Bunny OST"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/SubaruOutbackOnStreetAndDirt.mp4",
        channelName = "Off Road",
        channelHandle = "@OffRoadLife",
        description = "Subaru adventure 🏔️ #offroad #adventure #nature",
        likes = "1.9M",
        comments = "67K",
        shares = "134K",
        soundName = "Adventure Time"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
        channelName = "Sci-Fi Shorts",
        channelHandle = "@SciFiShorts",
        description = "Elephants Dream 🐘 #scifi #animation #future",
        likes = "3.7M",
        comments = "189K",
        shares = "290K",
        soundName = "Elephants Dream OST"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/VolkswagenGTIReview.mp4",
        channelName = "Car Reviews",
        channelHandle = "@CarReviews",
        description = "GTI Review 🔥 #volkswagen #gti #review",
        likes = "2.4M",
        comments = "82K",
        shares = "156K",
        soundName = "Original Sound"
    ),
    ShortVideo(
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/WeAreGoingOnBullrun.mp4",
        channelName = "Racing World",
        channelHandle = "@RacingWorld",
        description = "Bullrun adventure 🏁 #racing #bullrun #cars",
        likes = "1.7M",
        comments = "59K",
        shares = "112K",
        soundName = "Racing Beats"
    )
)

// ============================================================================
// MAIN ACTIVITY
// ============================================================================

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable edge-to-edge immersive experience
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        // Hide system bars for true fullscreen
        val windowInsetsController = WindowInsetsControllerCompat(window, window.decorView)
        windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
        windowInsetsController.systemBarsBehavior = 
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        
        setContent {
            ShortsAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Black
                ) {
                    ShortsScreen()
                }
            }
        }
    }
}

// ============================================================================
// THEME
// ============================================================================

@Composable
fun ShortsAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color.White,
            onPrimary = Color.Black,
            surface = Color.Black,
            onSurface = Color.White
        ),
        content = content
    )
}

// ============================================================================
// MAIN SHORTS SCREEN WITH VERTICAL PAGER
// ============================================================================

@Composable
fun ShortsScreen() {
    // Infinite scrolling: use a large number of pages
    val infinitePageCount = Int.MAX_VALUE
    val startIndex = infinitePageCount / 2
    
    val pagerState = rememberPagerState(
        initialPage = startIndex,
        pageCount = { infinitePageCount }
    )
    
    // Track current settled page for auto-play logic
    val currentPage by remember { derivedStateOf { pagerState.settledPage } }
    
    Box(modifier = Modifier.fillMaxSize()) {
        VerticalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            beyondViewportPageCount = 1
        ) { page ->
            val actualIndex = page.mod(sampleShorts.size)
            val shortVideo = sampleShorts[actualIndex]
            val isCurrentPage = page == currentPage
            
            ShortVideoPage(
                shortVideo = shortVideo,
                isCurrentPage = isCurrentPage,
                pageIndex = page
            )
        }
    }
}

// ============================================================================
// INDIVIDUAL SHORT VIDEO PAGE
// ============================================================================

@Composable
fun ShortVideoPage(
    shortVideo: ShortVideo,
    isCurrentPage: Boolean,
    pageIndex: Int
) {
    var isLiked by remember { mutableStateOf(false) }
    var isPaused by remember { mutableStateOf(false) }
    var videoProgress by remember { mutableFloatStateOf(0f) }
    var showHeartAnimation by remember { mutableStateOf(false) }
    
    // Reset pause state when switching pages
    LaunchedEffect(isCurrentPage) {
        if (!isCurrentPage) {
            isPaused = false
        }
    }
    
    // Handle heart animation visibility
    LaunchedEffect(showHeartAnimation) {
        if (showHeartAnimation) {
            delay(800)
            showHeartAnimation = false
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = {
                        isPaused = !isPaused
                    },
                    onDoubleTap = {
                        isLiked = true
                        showHeartAnimation = true
                    }
                )
            }
    ) {
        // ExoPlayer Video
        VideoPlayer(
            videoUrl = shortVideo.videoUrl,
            isCurrentPage = isCurrentPage && !isPaused,
            onProgressUpdate = { progress -> videoProgress = progress },
            modifier = Modifier.fillMaxSize()
        )
        
        // Bottom gradient overlay for text readability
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
        
        // Side action buttons (Like, Comment, Share, etc.)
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
                tint = if (isLiked) Color(0xFFFF0050) else Color.White,
                onClick = { isLiked = !isLiked }
            )
            
            // Comment Button
            ActionButton(
                icon = Icons.Outlined.ChatBubbleOutline,
                label = shortVideo.comments,
                onClick = { /* Handle comment */ }
            )
            
            // Share Button
            ActionButton(
                icon = Icons.Default.Share,
                label = shortVideo.shares,
                onClick = { /* Handle share */ }
            )
            
            // More Options
            ActionButton(
                icon = Icons.Default.MoreVert,
                label = "",
                onClick = { /* Handle more */ }
            )
        }
        
        // Bottom text info (Channel name, description, sound)
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 40.dp, end = 80.dp)
        ) {
            // Channel name with handle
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
                    .background(Color.White.copy(alpha = 0.1f))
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
        
        // Pause icon in center when paused
        if (isPaused) {
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.5f)),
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
        
        // Heart animation on double tap
        AnimatedVisibility(
            visible = showHeartAnimation,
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
                tint = Color(0xFFFF0050),
                modifier = Modifier.size(120.dp)
            )
        }
        
        // Progress bar at extreme bottom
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
                    .background(Color.White.copy(alpha = 0.3f))
            )
            // Progress indicator
            Box(
                modifier = Modifier
                    .fillMaxWidth(videoProgress)
                    .fillMaxHeight()
                    .background(Color.White)
            )
        }
    }
}

// ============================================================================
// ACTION BUTTON COMPONENT
// ============================================================================

@Composable
fun ActionButton(
    icon: ImageVector,
    label: String,
    tint: Color = Color.White,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.3f else 1f,
        label = "scale"
    )
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                isPressed = true
                onClick()
            }
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier
                .size(32.dp)
                .scale(scale)
        )
        if (label.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
    
    // Reset scale after animation
    LaunchedEffect(isPressed) {
        if (isPressed) {
            delay(150)
            isPressed = false
        }
    }
}

// ============================================================================
// EXOPLAYER VIDEO PLAYER COMPOSABLE
// ============================================================================

@OptIn(UnstableApi::class)
@Composable
fun VideoPlayer(
    videoUrl: String,
    isCurrentPage: Boolean,
    onProgressUpdate: (Float) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    
    // Create ExoPlayer instance
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.fromUri(Uri.parse(videoUrl))
            setMediaItem(mediaItem)
            repeatMode = Player.REPEAT_MODE_ONE
            prepare()
        }
    }
    
    // Handle play/pause based on current page
    LaunchedEffect(isCurrentPage) {
        if (isCurrentPage) {
            exoPlayer.play()
        } else {
            exoPlayer.pause()
        }
    }
    
    // Track video progress
    LaunchedEffect(exoPlayer) {
        while (true) {
            val duration = exoPlayer.duration
            val position = exoPlayer.currentPosition
            if (duration > 0) {
                onProgressUpdate(position.toFloat() / duration.toFloat())
            }
            delay(100) // Update every 100ms
        }
    }
    
    // Handle lifecycle events
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> exoPlayer.pause()
                Lifecycle.Event.ON_RESUME -> {
                    if (isCurrentPage) exoPlayer.play()
                }
                Lifecycle.Event.ON_DESTROY -> exoPlayer.release()
                else -> {}
            }
        }
        
        lifecycleOwner.lifecycle.addObserver(observer)
        
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            exoPlayer.release()
        }
    }
    
    // Render the PlayerView
    AndroidView(
        factory = { ctx ->
            PlayerView(ctx).apply {
                player = exoPlayer
                useController = false
                layoutParams = FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                resizeMode = AspectRatioFrameLayout.RESIZE_MODE_ZOOM
                setBackgroundColor(android.graphics.Color.BLACK)
            }
        },
        modifier = modifier
    )
}
