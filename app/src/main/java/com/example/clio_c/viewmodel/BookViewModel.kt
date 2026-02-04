package com.example.clio_c.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clio_c.model.Book
import com.example.clio_c.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * 书籍ViewModel
 */
class BookViewModel(context: Context) : ViewModel() {

    // 书籍仓库
    private val bookRepository = BookRepository(context)

    // 书籍列表状态
    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books

    // 收藏书籍列表状态
    private val _favoriteBooks = MutableStateFlow<List<Book>>(emptyList())
    val favoriteBooks: StateFlow<List<Book>> = _favoriteBooks

    // 加载状态
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // 错误信息状态
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    /**
     * 加载所有书籍
     */
    fun loadAllBooks() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _books.value = bookRepository.getAllBooks()
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载书籍失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 加载收藏的书籍
     */
    fun loadFavoriteBooks() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _favoriteBooks.value = bookRepository.getFavoriteBooks()
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载收藏书籍失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 根据阅读状态加载书籍
     */
    fun loadBooksByReadStatus(status: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _books.value = bookRepository.getBooksByReadStatus(status)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载书籍失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 根据类型加载书籍
     */
    fun loadBooksByGenre(genre: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _books.value = bookRepository.getBooksByGenre(genre)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "加载书籍失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 搜索书籍
     */
    fun searchBooks(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _books.value = bookRepository.searchBooks(query)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "搜索书籍失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * 添加书籍
     */
    fun addBook(book: Book) {
        viewModelScope.launch {
            try {
                bookRepository.insertBook(book)
                loadAllBooks() // 重新加载书籍列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "添加书籍失败: ${e.message}"
            }
        }
    }

    /**
     * 更新书籍
     */
    fun updateBook(book: Book) {
        viewModelScope.launch {
            try {
                bookRepository.updateBook(book)
                loadAllBooks() // 重新加载书籍列表
                loadFavoriteBooks() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新书籍失败: ${e.message}"
            }
        }
    }

    /**
     * 删除书籍
     */
    fun deleteBook(book: Book) {
        viewModelScope.launch {
            try {
                bookRepository.deleteBook(book)
                loadAllBooks() // 重新加载书籍列表
                loadFavoriteBooks() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "删除书籍失败: ${e.message}"
            }
        }
    }

    /**
     * 切换书籍收藏状态
     */
    fun toggleFavorite(book: Book) {
        viewModelScope.launch {
            try {
                bookRepository.toggleFavorite(book)
                loadAllBooks() // 重新加载书籍列表
                loadFavoriteBooks() // 重新加载收藏列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新收藏状态失败: ${e.message}"
            }
        }
    }

    /**
     * 更新书籍阅读状态
     */
    fun updateReadStatus(book: Book, status: String) {
        viewModelScope.launch {
            try {
                bookRepository.updateReadStatus(book, status)
                loadAllBooks() // 重新加载书籍列表
                _error.value = null
            } catch (e: Exception) {
                _error.value = "更新阅读状态失败: ${e.message}"
            }
        }
    }
}
