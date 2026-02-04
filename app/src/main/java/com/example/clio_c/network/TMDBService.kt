package com.example.clio_c.network

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * TMDB API 服务接口
 */
interface TMDBService {
    
    /**
     * 搜索电影
     * @param apiKey TMDB API 密钥
     * @param query 搜索关键词
     * @param page 页码
     */
    @GET("/3/search/movie")
    fun searchMovies(
        @Query("api_key") apiKey: String,
        @Query("query") query: String,
        @Query("page") page: Int = 1
    ): Call<MovieSearchResponse>
    
    /**
     * 获取电影详情
     * @param movieId 电影 ID
     * @param apiKey TMDB API 密钥
     */
    @GET("/3/movie/{movie_id}")
    fun getMovieDetails(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String
    ): Call<MovieDetailResponse>
    
    /**
     * 获取热门电影
     * @param apiKey TMDB API 密钥
     * @param page 页码
     */
    @GET("/3/movie/popular")
    fun getPopularMovies(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int = 1
    ): Call<MovieSearchResponse>
    
    /**
     * 搜索电视剧
     * @param apiKey TMDB API 密钥
     * @param query 搜索关键词
     * @param page 页码
     */
    @GET("/3/search/tv")
    fun searchTVShows(
        @Query("api_key") apiKey: String,
        @Query("query") query: String,
        @Query("page") page: Int = 1
    ): Call<TVShowSearchResponse>
    
    /**
     * 获取电视剧详情
     * @param tvShowId 电视剧 ID
     * @param apiKey TMDB API 密钥
     */
    @GET("/3/tv/{tv_id}")
    fun getTVShowDetails(
        @Path("tv_id") tvShowId: Int,
        @Query("api_key") apiKey: String
    ): Call<TVShowDetailResponse>
    
    /**
     * 获取热门电视剧
     * @param apiKey TMDB API 密钥
     * @param page 页码
     */
    @GET("/3/tv/popular")
    fun getPopularTVShows(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int = 1
    ): Call<TVShowSearchResponse>
}
