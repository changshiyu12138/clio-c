package com.example.clio_c.repository

import android.content.Context
import com.example.clio_c.data.AppDatabase
import com.example.clio_c.model.TVShow

/**
 * 电视剧仓库类
 */
class TVShowRepository(context: Context) {

    // 电视剧数据访问对象
    private val tvShowDao = AppDatabase.getInstance(context).tvShowDao()

    /**
     * 获取所有电视剧
     */
    fun getAllTVShows(): List<TVShow> {
        return tvShowDao.getAllTVShows()
    }

    /**
     * 根据 ID 获取电视剧
     */
    fun getTVShowById(id: Int): TVShow? {
        return tvShowDao.getTVShowById(id)
    }

    /**
     * 获取收藏的电视剧
     */
    fun getFavoriteTVShows(): List<TVShow> {
        return tvShowDao.getFavoriteTVShows()
    }

    /**
     * 根据观看状态获取电视剧
     */
    fun getTVShowsByWatchStatus(status: String): List<TVShow> {
        return tvShowDao.getTVShowsByWatchStatus(status)
    }

    /**
     * 根据类型获取电视剧
     */
    fun getTVShowsByGenre(genre: String): List<TVShow> {
        return tvShowDao.getTVShowsByGenre("%$genre%")
    }

    /**
     * 搜索电视剧
     */
    fun searchTVShows(query: String): List<TVShow> {
        return tvShowDao.searchTVShows("%$query%")
    }

    /**
     * 插入电视剧
     */
    fun insertTVShow(tvShow: TVShow): Long {
        return tvShowDao.insertTVShow(tvShow)
    }

    /**
     * 更新电视剧
     */
    fun updateTVShow(tvShow: TVShow) {
        tvShowDao.updateTVShow(tvShow)
    }

    /**
     * 删除电视剧
     */
    fun deleteTVShow(tvShow: TVShow) {
        tvShowDao.deleteTVShow(tvShow)
    }

    /**
     * 批量删除电视剧
     */
    fun deleteTVShowsByIds(ids: List<Int>) {
        tvShowDao.deleteTVShowsByIds(ids)
    }

    /**
     * 切换电视剧收藏状态
     */
    fun toggleFavorite(tvShow: TVShow) {
        val updatedTVShow = tvShow.copy(isFavorite = !tvShow.isFavorite)
        tvShowDao.updateTVShow(updatedTVShow)
    }

    /**
     * 更新电视剧观看状态
     */
    fun updateWatchStatus(tvShow: TVShow, status: String) {
        val updatedTVShow = tvShow.copy(watchStatus = status)
        tvShowDao.updateTVShow(updatedTVShow)
    }
}
