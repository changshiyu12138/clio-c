package com.example.clio_c.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 书籍数据模型
 */
@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val author: String,
    val publisher: String,
    val publishYear: String,
    val pages: Int,
    val genre: String,
    val rating: Float,
    val cover: String?,
    val synopsis: String,
    val isFavorite: Boolean = false,
    val readStatus: String = "未读" // 未读、想读、已读
)
