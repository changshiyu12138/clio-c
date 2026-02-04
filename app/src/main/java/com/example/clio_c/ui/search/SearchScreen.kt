package com.example.clio_c.ui.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.clio_c.model.Book
import com.example.clio_c.model.Movie
import com.example.clio_c.model.TVShow
import com.example.clio_c.navigation.Screen
import com.example.clio_c.viewmodel.BookViewModel
import com.example.clio_c.viewmodel.MovieViewModel
import com.example.clio_c.viewmodel.TVShowViewModel

/**
 * 搜索页面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController) {
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current
    
    // 搜索输入
    var searchQuery by remember { mutableStateOf(TextFieldValue()) }
    
    // ViewModel
    val movieViewModel = remember { MovieViewModel(context) }
    val tvShowViewModel = remember { TVShowViewModel(context) }
    val bookViewModel = remember { BookViewModel(context) }
    
    // 搜索结果
    val movies = movieViewModel.movies.collectAsState().value
    val tvShows = tvShowViewModel.tvShows.collectAsState().value
    val books = bookViewModel.books.collectAsState().value
    
    // 执行搜索
    fun performSearch(query: String) {
        if (query.isNotEmpty()) {
            movieViewModel.searchMovies(query)
            tvShowViewModel.searchTVShows(query)
            bookViewModel.searchBooks(query)
        }
    }
    
    // 当搜索查询改变时执行搜索
    LaunchedEffect(searchQuery.text) {
        if (searchQuery.text.isNotEmpty()) {
            performSearch(searchQuery.text)
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "搜索") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(16.dp)
        ) {
            // 搜索输入框
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = "搜索电影、电视剧、书籍") },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_menu_search),
                        contentDescription = "搜索"
                    )
                },
                trailingIcon = {
                    if (searchQuery.text.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = TextFieldValue() }) {
                            Icon(
                                painter = painterResource(id = android.R.drawable.ic_delete),
                                contentDescription = "清除"
                            )
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        performSearch(searchQuery.text)
                        keyboardController?.hide()
                    }
                )
            )
            
            // 搜索结果
            if (searchQuery.text.isNotEmpty()) {
                // 电影搜索结果
                if (movies.isNotEmpty()) {
                    Text(
                        text = "电影",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                    )
                    
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(movies) {
                            SearchResultCard(
                                title = it.title,
                                subtitle = "${it.year} | ${it.genre}",
                                type = "电影",
                                onClick = {
                                    navController.navigate(Screen.MovieDetail.route + "/${it.id}")
                                }
                            )
                        }
                    }
                }
                
                // 电视剧搜索结果
                if (tvShows.isNotEmpty()) {
                    Text(
                        text = "电视剧",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                    )
                    
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(tvShows) {
                            SearchResultCard(
                                title = it.title,
                                subtitle = "${it.year} | ${it.seasons}季",
                                type = "电视剧",
                                onClick = {
                                    navController.navigate(Screen.TVShowDetail.route + "/${it.id}")
                                }
                            )
                        }
                    }
                }
                
                // 书籍搜索结果
                if (books.isNotEmpty()) {
                    Text(
                        text = "书籍",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                    )
                    
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(books) {
                            SearchResultCard(
                                title = it.title,
                                subtitle = "${it.author} | ${it.publishYear}",
                                type = "书籍",
                                onClick = {
                                    navController.navigate(Screen.BookDetail.route + "/${it.id}")
                                }
                            )
                        }
                    }
                }
                
                // 无搜索结果
                if (movies.isEmpty() && tvShows.isEmpty() && books.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "没有找到相关内容")
                    }
                }
            } else {
                // 搜索提示
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "请输入搜索内容")
                }
            }
        }
    }
}

/**
 * 搜索结果卡片
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchResultCard(
    title: String,
    subtitle: String,
    type: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Surface(
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(4.dp)
                    .padding(6.dp),
                color = when (type) {
                    "电影" -> MaterialTheme.colorScheme.primaryContainer
                    "电视剧" -> MaterialTheme.colorScheme.secondaryContainer
                    "书籍" -> MaterialTheme.colorScheme.tertiaryContainer
                    else -> MaterialTheme.colorScheme.surfaceVariant
                },
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = type,
                    style = MaterialTheme.typography.labelSmall,
                    color = when (type) {
                        "电影" -> MaterialTheme.colorScheme.primary
                        "电视剧" -> MaterialTheme.colorScheme.secondary
                        "书籍" -> MaterialTheme.colorScheme.tertiary
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        }
    }
}
