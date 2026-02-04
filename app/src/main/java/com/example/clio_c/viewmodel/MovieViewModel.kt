package com.example.clio_c.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clio_c.model.Movie
import com.example.clio_c.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * 电影ViewModel
 */
class MovieViewModel(context: Context) : ViewModel() {

    // 电影仓库
    private val movieRepository = MovieRepository(context)

    // 电影列表状态
    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    // 收藏电影列表状态
    private val _favoriteMovies = MutableStateFlow<List<Movie>>(emptyList())
    val favoriteMovies: StateFlow<List<Movie>> = _favoriteMovies

    // 加载状态
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // 错误信息状态
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    /**
     * 加载所有电影
     */
    fun loadAllMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _movies.value = movieRepository.getAllMovies()
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载电影失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 加载收藏的电影
     */
    fun loadFavoriteMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _favoriteMovies.value = movieRepository.getFavoriteMovies()
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载收藏电影失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 根据观看状态加载电影
     */
    fun loadMoviesByWatchStatus(status: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _movies.value = movieRepository.getMoviesByWatchStatus(status)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载电影失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 根据类型加载电影
     */
    fun loadMoviesByGenre(genre: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _movies.value = movieRepository.getMoviesByGenre(genre)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载电影失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 搜索电影
     */
    fun searchMovies(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _movies.value = movieRepository.searchMovies(query)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "搜索电影失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 添加电影
     */
    fun addMovie(movie: Movie) {
        viewModelScope.launch {
            try {
                movieRepository.insertMovie(movie)
                loadAllMovies() // 重新加载电影列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "添加电影失败: ${e.message}"
            }
        }
    }

    /**
     * 更新电影
     */
    fun updateMovie(movie: Movie) {
        viewModelScope.launch {
            try {
                movieRepository.updateMovie(movie)
                loadAllMovies() // 重新加载电影列表
                loadFavoriteMovies() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新电影失败: ${e.message}"
            }
        }
    }

    /**
     * 删除电影
     */
    fun deleteMovie(movie: Movie) {
        viewModelScope.launch {
            try {
                movieRepository.deleteMovie(movie)
                loadAllMovies() // 重新加载电影列表
                loadFavoriteMovies() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "删除电影失败: ${e.message}"
            }
        }
    }

    /**
     * 切换电影收藏状态
     */
    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            try {
                movieRepository.toggleFavorite(movie)
                loadAllMovies() // 重新加载电影列表
                loadFavoriteMovies() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新收藏状态失败: ${e.message}"
            }
        }
    }

    /**
     * 更新电影观看状态
     */
    fun updateWatchStatus(movie: Movie, status: String) {
        viewModelScope.launch {
            try {
                movieRepository.updateWatchStatus(movie, status)
                loadAllMovies() // 重新加载电影列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新观看状态失败: ${e.message}"
            }
        }
    }
}
