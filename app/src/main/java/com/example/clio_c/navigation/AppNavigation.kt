package com.example.clio_c.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clio_c.ui.auth.LoginScreen
import com.example.clio_c.ui.auth.RegisterScreen
import com.example.clio_c.ui.book.AddBookScreen
import com.example.clio_c.ui.book.BookDetailScreen
import com.example.clio_c.ui.book.BookListScreen
import com.example.clio_c.ui.home.HomeScreen
import com.example.clio_c.ui.movie.AddMovieScreen
import com.example.clio_c.ui.movie.MovieDetailScreen
import com.example.clio_c.ui.movie.MovieListScreen
import com.example.clio_c.ui.search.SearchScreen
import com.example.clio_c.ui.setting.SettingsScreen
import com.example.clio_c.ui.tvshow.AddTVShowScreen
import com.example.clio_c.ui.tvshow.TVShowDetailScreen
import com.example.clio_c.ui.tvshow.TVShowListScreen

/**
 * 应用导航图
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // 主页面
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        
        // 电影列表页面
        composable(Screen.MovieList.route) {
            MovieListScreen(navController = navController)
        }
        
        // 电视剧列表页面
        composable(Screen.TVShowList.route) {
            TVShowListScreen(navController = navController)
        }
        
        // 书籍列表页面
        composable(Screen.BookList.route) {
            BookListScreen(navController = navController)
        }
        
        // 搜索页面
        composable(Screen.Search.route) {
            SearchScreen(navController = navController)
        }
        
        // 设置页面
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
        
        // 电影详情页面
        composable(Screen.MovieDetail.route + "/{id}") {backStackEntry ->
            val movieId = backStackEntry.arguments?.getString("id")?.toIntOrNull()
            MovieDetailScreen(navController = navController, movieId = movieId)
        }
        
        // 电视剧详情页面
        composable(Screen.TVShowDetail.route + "/{id}") {backStackEntry ->
            val tvShowId = backStackEntry.arguments?.getString("id")?.toIntOrNull()
            TVShowDetailScreen(navController = navController, tvShowId = tvShowId)
        }
        
        // 书籍详情页面
        composable(Screen.BookDetail.route + "/{id}") {backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("id")?.toIntOrNull()
            BookDetailScreen(navController = navController, bookId = bookId)
        }
        
        // 添加电影页面
        composable(Screen.AddMovie.route) {
            AddMovieScreen(navController = navController)
        }
        
        // 添加电视剧页面
        composable(Screen.AddTVShow.route) {
            AddTVShowScreen(navController = navController)
        }
        
        // 添加书籍页面
        composable(Screen.AddBook.route) {
            AddBookScreen(navController = navController)
        }
        
        // 登录页面
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        
        // 注册页面
        composable(Screen.Register.route) {
            RegisterScreen(navController = navController)
        }
    }
}

/**
 * 屏幕路由定义
 */
enum class Screen(val route: String) {
    Home("home"),
    MovieList("movie_list"),
    TVShowList("tvshow_list"),
    BookList("book_list"),
    Search("search"),
    Settings("settings"),
    MovieDetail("movie_detail"),
    TVShowDetail("tvshow_detail"),
    BookDetail("book_detail"),
    AddMovie("add_movie"),
    AddTVShow("add_tvshow"),
    AddBook("add_book"),
    Login("login"),
    Register("register")
}
