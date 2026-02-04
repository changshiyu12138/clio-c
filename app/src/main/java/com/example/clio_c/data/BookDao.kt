package com.example.clio_c.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.clio_c.model.Book

/**
 * 书籍数据访问对象
 */
@Dao
interface BookDao {

    /**
     * 获取所有书籍
     */
    @Query("SELECT * FROM books ORDER BY id DESC")
    fun getAllBooks(): List<Book>

    /**
     * 根据 ID 获取书籍
     */
    @Query("SELECT * FROM books WHERE id = :id")
    fun getBookById(id: Int): Book?

    /**
     * 获取收藏的书籍
     */
    @Query("SELECT * FROM books WHERE isFavorite = 1 ORDER BY id DESC")
    fun getFavoriteBooks(): List<Book>

    /**
     * 根据阅读状态获取书籍
     */
    @Query("SELECT * FROM books WHERE readStatus = :status ORDER BY id DESC")
    fun getBooksByReadStatus(status: String): List<Book>

    /**
     * 根据类型获取书籍
     */
    @Query("SELECT * FROM books WHERE genre LIKE :genre ORDER BY id DESC")
    fun getBooksByGenre(genre: String): List<Book>

    /**
     * 搜索书籍
     */
    @Query("SELECT * FROM books WHERE title LIKE :query OR author LIKE :query OR publisher LIKE :query ORDER BY id DESC")
    fun searchBooks(query: String): List<Book>

    /**
     * 插入书籍
     */
    @Insert
    fun insertBook(book: Book): Long

    /**
     * 更新书籍
     */
    @Update
    fun updateBook(book: Book)

    /**
     * 删除书籍
     */
    @Delete
    fun deleteBook(book: Book)

    /**
     * 批量删除书籍
     */
    @Query("DELETE FROM books WHERE id IN (:ids)")
    fun deleteBooksByIds(ids: List<Int>)
}
