package com.example.clio_c.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.clio_c.model.TVShow

/**
 * 电视剧数据访问对象
 */
@Dao
interface TVShowDao {

    /**
     * 获取所有电视剧
     */
    @Query("SELECT * FROM tv_shows ORDER BY id DESC")
    fun getAllTVShows(): List<TVShow>

    /**
     * 根据 ID 获取电视剧
     */
    @Query("SELECT * FROM tv_shows WHERE id = :id")
    fun getTVShowById(id: Int): TVShow?

    /**
     * 获取收藏的电视剧
     */
    @Query("SELECT * FROM tv_shows WHERE isFavorite = 1 ORDER BY id DESC")
    fun getFavoriteTVShows(): List<TVShow>

    /**
     * 根据观看状态获取电视剧
     */
    @Query("SELECT * FROM tv_shows WHERE watchStatus = :status ORDER BY id DESC")
    fun getTVShowsByWatchStatus(status: String): List<TVShow>

    /**
     * 根据类型获取电视剧
     */
    @Query("SELECT * FROM tv_shows WHERE genre LIKE :genre ORDER BY id DESC")
    fun getTVShowsByGenre(genre: String): List<TVShow>

    /**
     * 搜索电视剧
     */
    @Query("SELECT * FROM tv_shows WHERE title LIKE :query OR director LIKE :query OR actors LIKE :query ORDER BY id DESC")
    fun searchTVShows(query: String): List<TVShow>

    /**
     * 插入电视剧
     */
    @Insert
    fun insertTVShow(tvShow: TVShow): Long

    /**
     * 更新电视剧
     */
    @Update
    fun updateTVShow(tvShow: TVShow)

    /**
     * 删除电视剧
     */
    @Delete
    fun deleteTVShow(tvShow: TVShow)

    /**
     * 批量删除电视剧
     */
    @Query("DELETE FROM tv_shows WHERE id IN (:ids)")
    fun deleteTVShowsByIds(ids: List<Int>)
}
