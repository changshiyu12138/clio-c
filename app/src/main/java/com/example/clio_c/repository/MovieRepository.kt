package com.example.clio_c.repository

import android.content.Context
import com.example.clio_c.data.AppDatabase
import com.example.clio_c.model.Movie

/**
 * 电影仓库类
 */
class MovieRepository(context: Context) {

    // 电影数据访问对象
    private val movieDao = AppDatabase.getInstance(context).movieDao()

    /**
     * 获取所有电影
     */
    fun getAllMovies(): List<Movie> {
        return movieDao.getAllMovies()
    }

    /**
     * 根据 ID 获取电影
     */
    fun getMovieById(id: Int): Movie? {
        return movieDao.getMovieById(id)
    }

    /**
     * 获取收藏的电影
     */
    fun getFavoriteMovies(): List<Movie> {
        return movieDao.getFavoriteMovies()
    }

    /**
     * 根据观看状态获取电影
     */
    fun getMoviesByWatchStatus(status: String): List<Movie> {
        return movieDao.getMoviesByWatchStatus(status)
    }

    /**
     * 根据类型获取电影
     */
    fun getMoviesByGenre(genre: String): List<Movie> {
        return movieDao.getMoviesByGenre("%$genre%")
    }

    /**
     * 搜索电影
     */
    fun searchMovies(query: String): List<Movie> {
        return movieDao.searchMovies("%$query%")
    }

    /**
     * 插入电影
     */
    fun insertMovie(movie: Movie): Long {
        return movieDao.insertMovie(movie)
    }

    /**
     * 更新电影
     */
    fun updateMovie(movie: Movie) {
        movieDao.updateMovie(movie)
    }

    /**
     * 删除电影
     */
    fun deleteMovie(movie: Movie) {
        movieDao.deleteMovie(movie)
    }

    /**
     * 批量删除电影
     */
    fun deleteMoviesByIds(ids: List<Int>) {
        movieDao.deleteMoviesByIds(ids)
    }

    /**
     * 切换电影收藏状态
     */
    fun toggleFavorite(movie: Movie) {
        val updatedMovie = movie.copy(isFavorite = !movie.isFavorite)
        movieDao.updateMovie(updatedMovie)
    }

    /**
     * 更新电影观看状态
     */
    fun updateWatchStatus(movie: Movie, status: String) {
        val updatedMovie = movie.copy(watchStatus = status)
        movieDao.updateMovie(updatedMovie)
    }
}
