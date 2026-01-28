package com.example.shorts.data.model


data class ShortVideo(
    val id: String = "",
    val videoUrl: String,
    val channelName: String,
    val channelHandle: String,
    val description: String,
    val likes: String,
    val comments: String,
    val shares: String,
    val soundName: String
)
