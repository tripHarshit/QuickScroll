package com.example.shorts.domain.repository

import com.example.shorts.data.model.ShortVideo

interface ShortsRepository {
    fun getShortVideos(): List<ShortVideo>
    fun getVideoByIndex(index: Int): ShortVideo?
    fun getVideoCount(): Int
}
