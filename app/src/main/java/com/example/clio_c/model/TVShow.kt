package com.example.clio_c.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 电视剧数据模型
 */
@Entity(tableName = "tv_shows")
data class TVShow(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val year: String,
    val seasons: Int,
    val episodes: Int,
    val director: String,
    val actors: String,
    val genre: String,
    val rating: Float,
    val poster: String?,
    val synopsis: String,
    val isFavorite: Boolean = false,
    val watchStatus: String = "未看" // 未看、想看、已看
)
