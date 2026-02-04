package com.example.clio_c.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clio_c.model.TVShow
import com.example.clio_c.repository.TVShowRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * 电视剧ViewModel
 */
class TVShowViewModel(context: Context) : ViewModel() {

    // 电视剧仓库
    private val tvShowRepository = TVShowRepository(context)

    // 电视剧列表状态
    private val _tvShows = MutableStateFlow<List<TVShow>>(emptyList())
    val tvShows: StateFlow<List<TVShow>> = _tvShows

    // 收藏电视剧列表状态
    private val _favoriteTVShows = MutableStateFlow<List<TVShow>>(emptyList())
    val favoriteTVShows: StateFlow<List<TVShow>> = _favoriteTVShows

    // 加载状态
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // 错误信息状态
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    /**
     * 加载所有电视剧
     */
    fun loadAllTVShows() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _tvShows.value = tvShowRepository.getAllTVShows()
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载电视剧失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 加载收藏的电视剧
     */
    fun loadFavoriteTVShows() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _favoriteTVShows.value = tvShowRepository.getFavoriteTVShows()
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载收藏电视剧失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 根据观看状态加载电视剧
     */
    fun loadTVShowsByWatchStatus(status: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _tvShows.value = tvShowRepository.getTVShowsByWatchStatus(status)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载电视剧失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 根据类型加载电视剧
     */
    fun loadTVShowsByGenre(genre: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _tvShows.value = tvShowRepository.getTVShowsByGenre(genre)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载电视剧失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 搜索电视剧
     */
    fun searchTVShows(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _tvShows.value = tvShowRepository.searchTVShows(query)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "搜索电视剧失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 添加电视剧
     */
    fun addTVShow(tvShow: TVShow) {
        viewModelScope.launch {
            try {
                tvShowRepository.insertTVShow(tvShow)
                loadAllTVShows() // 重新加载电视剧列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "添加电视剧失败: ${e.message}"
            }
        }
    }

    /**
     * 更新电视剧
     */
    fun updateTVShow(tvShow: TVShow) {
        viewModelScope.launch {
            try {
                tvShowRepository.updateTVShow(tvShow)
                loadAllTVShows() // 重新加载电视剧列表
                loadFavoriteTVShows() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新电视剧失败: ${e.message}"
            }
        }
    }

    /**
     * 删除电视剧
     */
    fun deleteTVShow(tvShow: TVShow) {
        viewModelScope.launch {
            try {
                tvShowRepository.deleteTVShow(tvShow)
                loadAllTVShows() // 重新加载电视剧列表
                loadFavoriteTVShows() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "删除电视剧失败: ${e.message}"
            }
        }
    }

    /**
     * 切换电视剧收藏状态
     */
    fun toggleFavorite(tvShow: TVShow) {
        viewModelScope.launch {
            try {
                tvShowRepository.toggleFavorite(tvShow)
                loadAllTVShows() // 重新加载电视剧列表
                loadFavoriteTVShows() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新收藏状态失败: ${e.message}"
            }
        }
    }

    /**
     * 更新电视剧观看状态
     */
    fun updateWatchStatus(tvShow: TVShow, status: String) {
        viewModelScope.launch {
            try {
                tvShowRepository.updateWatchStatus(tvShow, status)
                loadAllTVShows() // 重新加载电视剧列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新观看状态失败: ${e.message}"
            }
        }
    }
}
