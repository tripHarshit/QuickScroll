package com.example.shorts.data.repository

import com.example.shorts.data.model.ShortVideo
import com.example.shorts.data.source.SampleDataSource
import com.example.shorts.domain.repository.ShortsRepository

class ShortsRepositoryImpl : ShortsRepository {
    
    private val videos: List<ShortVideo> = SampleDataSource.getShortVideos()
    
    override fun getShortVideos(): List<ShortVideo> = videos
    
    override fun getVideoByIndex(index: Int): ShortVideo? {
        return if (index in videos.indices) videos[index] else null
    }
    
    override fun getVideoCount(): Int = videos.size
}
