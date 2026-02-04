package com.example.clio_c.network

/**
 * 电影搜索响应
 */
data class MovieSearchResponse(
    val page: Int,
    val results: List<MovieResult>,
    val total_pages: Int,
    val total_results: Int
)

/**
 * 电影结果项
 */
data class MovieResult(
    val adult: Boolean,
    val backdrop_path: String?,
    val genre_ids: List<Int>,
    val id: Int,
    val original_language: String,
    val original_title: String,
    val overview: String,
    val popularity: Double,
    val poster_path: String?,
    val release_date: String,
    val title: String,
    val video: Boolean,
    val vote_average: Double,
    val vote_count: Int
)

/**
 * 电影详情响应
 */
data class MovieDetailResponse(
    val adult: Boolean,
    val backdrop_path: String?,
    val belongs_to_collection: Any?,
    val budget: Int,
    val genres: List<Genre>,
    val homepage: String?,
    val id: Int,
    val imdb_id: String?,
    val original_language: String,
    val original_title: String,
    val overview: String,
    val popularity: Double,
    val poster_path: String?,
    val production_companies: List<ProductionCompany>,
    val production_countries: List<ProductionCountry>,
    val release_date: String,
    val revenue: Int,
    val runtime: Int?,
    val spoken_languages: List<SpokenLanguage>,
    val status: String,
    val tagline: String?,
    val title: String,
    val video: Boolean,
    val vote_average: Double,
    val vote_count: Int
)

/**
 * 电视剧搜索响应
 */
data class TVShowSearchResponse(
    val page: Int,
    val results: List<TVShowResult>,
    val total_pages: Int,
    val total_results: Int
)

/**
 * 电视剧结果项
 */
data class TVShowResult(
    val backdrop_path: String?,
    val first_air_date: String,
    val genre_ids: List<Int>,
    val id: Int,
    val name: String,
    val origin_country: List<String>,
    val original_language: String,
    val original_name: String,
    val overview: String,
    val popularity: Double,
    val poster_path: String?,
    val vote_average: Double,
    val vote_count: Int
)

/**
 * 电视剧详情响应
 */
data class TVShowDetailResponse(
    val adult: Boolean,
    val backdrop_path: String?,
    val created_by: List<CreatedBy>,
    val episode_run_time: List<Int>,
    val first_air_date: String,
    val genres: List<Genre>,
    val homepage: String?,
    val id: Int,
    val in_production: Boolean,
    val languages: List<String>,
    val last_air_date: String,
    val last_episode_to_air: Episode,
    val name: String,
    val next_episode_to_air: Any?,
    val networks: List<Network>,
    val number_of_episodes: Int,
    val number_of_seasons: Int,
    val origin_country: List<String>,
    val original_language: String,
    val original_name: String,
    val overview: String,
    val popularity: Double,
    val poster_path: String?,
    val production_companies: List<ProductionCompany>,
    val production_countries: List<ProductionCountry>,
    val seasons: List<Season>,
    val spoken_languages: List<SpokenLanguage>,
    val status: String,
    val tagline: String?,
    val type: String,
    val vote_average: Double,
    val vote_count: Int
)

/**
 * 类型
 */
data class Genre(
    val id: Int,
    val name: String
)

/**
 * 制作公司
 */
data class ProductionCompany(
    val id: Int,
    val logo_path: String?,
    val name: String,
    val origin_country: String
)

/**
 * 制作国家
 */
data class ProductionCountry(
    val iso_3166_1: String,
    val name: String
)

/**
 * 语言
 */
data class SpokenLanguage(
    val english_name: String,
    val iso_639_1: String,
    val name: String
)

/**
 * 创建者
 */
data class CreatedBy(
    val id: Int,
    val credit_id: String,
    val name: String,
    val gender: Int?,
    val profile_path: String?
)

/**
 * 剧集
 */
data class Episode(
    val id: Int,
    val name: String,
    val overview: String,
    val vote_average: Double,
    val vote_count: Int,
    val air_date: String,
    val episode_number: Int,
    val production_code: String,
    val runtime: Int?,
    val season_number: Int,
    val show_id: Int,
    val still_path: String?
)

/**
 * 网络
 */
data class Network(
    val id: Int,
    val logo_path: String?,
    val name: String,
    val origin_country: String
)

/**
 * 季节
 */
data class Season(
    val air_date: String,
    val episode_count: Int,
    val id: Int,
    val name: String,
    val overview: String,
    val poster_path: String?,
    val season_number: Int,
    val vote_average: Double
)
