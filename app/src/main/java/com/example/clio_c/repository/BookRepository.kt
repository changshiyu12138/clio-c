package com.example.clio_c.repository

import android.content.Context
import com.example.clio_c.data.AppDatabase
import com.example.clio_c.model.Book

/**
 * 书籍仓库类
 */
class BookRepository(context: Context) {

    // 书籍数据访问对象
    private val bookDao = AppDatabase.getInstance(context).bookDao()

    /**
     * 获取所有书籍
     */
    fun getAllBooks(): List<Book> {
        return bookDao.getAllBooks()
    }

    /**
     * 根据 ID 获取书籍
     */
    fun getBookById(id: Int): Book? {
        return bookDao.getBookById(id)
    }

    /**
     * 获取收藏的书籍
     */
    fun getFavoriteBooks(): List<Book> {
        return bookDao.getFavoriteBooks()
    }

    /**
     * 根据阅读状态获取书籍
     */
    fun getBooksByReadStatus(status: String): List<Book> {
        return bookDao.getBooksByReadStatus(status)
    }

    /**
     * 根据类型获取书籍
     */
    fun getBooksByGenre(genre: String): List<Book> {
        return bookDao.getBooksByGenre("%$genre%")
    }

    /**
     * 搜索书籍
     */
    fun searchBooks(query: String): List<Book> {
        return bookDao.searchBooks("%$query%")
    }

    /**
     * 插入书籍
     */
    fun insertBook(book: Book): Long {
        return bookDao.insertBook(book)
    }

    /**
     * 更新书籍
     */
    fun updateBook(book: Book) {
        bookDao.updateBook(book)
    }

    /**
     * 删除书籍
     */
    fun deleteBook(book: Book) {
        bookDao.deleteBook(book)
    }

    /**
     * 批量删除书籍
     */
    fun deleteBooksByIds(ids: List<Int>) {
        bookDao.deleteBooksByIds(ids)
    }

    /**
     * 切换书籍收藏状态
     */
    fun toggleFavorite(book: Book) {
        val updatedBook = book.copy(isFavorite = !book.isFavorite)
        bookDao.updateBook(updatedBook)
    }

    /**
     * 更新书籍阅读状态
     */
    fun updateReadStatus(book: Book, status: String) {
        val updatedBook = book.copy(readStatus = status)
        bookDao.updateBook(updatedBook)
    }
}
