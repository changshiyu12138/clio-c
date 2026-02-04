package com.example.clio_c.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.clio_c.model.Book
import com.example.clio_c.model.Movie
import com.example.clio_c.model.TVShow

/**
 * 应用数据库类
 */
@Database(
    entities = [
        Movie::class,
        TVShow::class,
        Book::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    /**
     * 获取电影数据访问对象
     */
    abstract fun movieDao(): MovieDao

    /**
     * 获取电视剧数据访问对象
     */
    abstract fun tvShowDao(): TVShowDao

    /**
     * 获取书籍数据访问对象
     */
    abstract fun bookDao(): BookDao

    companion object {
        // 数据库实例
        private var instance: AppDatabase? = null

        /**
         * 获取数据库实例
         */
        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "clio_c_db"
                ).build().also {
                    instance = it
                }
            }
        }
    }
}
