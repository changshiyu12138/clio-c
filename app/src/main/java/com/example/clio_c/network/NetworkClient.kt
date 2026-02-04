package com.example.clio_c.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * 网络客户端
 */
object NetworkClient {
    
    // TMDB API 基础 URL
    private const val TMDB_BASE_URL = "https://api.themoviedb.org"
    
    // 认证服务基础 URL（示例，实际应该使用真实的后端 API URL）
    private const val AUTH_BASE_URL = "https://api.clio-c.com"
    
    /**
     * 获取 TMDBService 实例
     */
    fun getTMDBService(): TMDBService {
        val retrofit = Retrofit.Builder()
            .baseUrl(TMDB_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        return retrofit.create(TMDBService::class.java)
    }
    
    /**
     * 获取 AuthService 实例
     */
    fun getAuthService(): AuthService {
        val retrofit = Retrofit.Builder()
            .baseUrl(AUTH_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        return retrofit.create(AuthService::class.java)
    }
}
