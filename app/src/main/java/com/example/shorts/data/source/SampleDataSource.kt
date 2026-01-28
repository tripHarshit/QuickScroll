package com.example.shorts.data.source

import com.example.shorts.data.model.ShortVideo

object SampleDataSource {
    
    fun getShortVideos(): List<ShortVideo> = listOf(
        ShortVideo(
            id = "1",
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
            id = "2",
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
            id = "3",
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
            id = "4",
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
            id = "5",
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
            id = "6",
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
            id = "7",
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
            id = "8",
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
            id = "9",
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
            id = "10",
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
}
