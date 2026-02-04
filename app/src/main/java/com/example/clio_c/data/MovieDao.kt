package com.example.clio_c.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.clio_c.model.Movie

/**
 * 电影数据访问对象
 */
@Dao
interface MovieDao {

    /**
     * 获取所有电影
     */
    @Query("SELECT * FROM movies ORDER BY id DESC")
    fun getAllMovies(): List<Movie>

    /**
     * 根据 ID 获取电影
     */
    @Query("SELECT * FROM movies WHERE id = :id")
    fun getMovieById(id: Int): Movie?

    /**
     * 获取收藏的电影
     */
    @Query("SELECT * FROM movies WHERE isFavorite = 1 ORDER BY id DESC")
    fun getFavoriteMovies(): List<Movie>

    /**
     * 根据观看状态获取电影
     */
    @Query("SELECT * FROM movies WHERE watchStatus = :status ORDER BY id DESC")
    fun getMoviesByWatchStatus(status: String): List<Movie>

    /**
     * 根据类型获取电影
     */
    @Query("SELECT * FROM movies WHERE genre LIKE :genre ORDER BY id DESC")
    fun getMoviesByGenre(genre: String): List<Movie>

    /**
     * 搜索电影
     */
    @Query("SELECT * FROM movies WHERE title LIKE :query OR director LIKE :query OR actors LIKE :query ORDER BY id DESC")
    fun searchMovies(query: String): List<Movie>

    /**
     * 插入电影
     */
    @Insert
    fun insertMovie(movie: Movie): Long

    /**
     * 更新电影
     */
    @Update
    fun updateMovie(movie: Movie)

    /**
     * 删除电影
     */
    @Delete
    fun deleteMovie(movie: Movie)

    /**
     * 批量删除电影
     */
    @Query("DELETE FROM movies WHERE id IN (:ids)")
    fun deleteMoviesByIds(ids: List<Int>)
}
