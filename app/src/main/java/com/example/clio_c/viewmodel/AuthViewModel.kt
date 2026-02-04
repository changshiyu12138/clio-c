package com.example.clio_c.viewmodel

import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clio_c.model.AuthResponse
import com.example.clio_c.model.LoginRequest
import com.example.clio_c.model.RegisterRequest
import com.example.clio_c.model.User
import com.example.clio_c.network.AuthService
import com.example.clio_c.network.NetworkClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * 用户认证 ViewModel
 */
class AuthViewModel(private val context: Context) : ViewModel() {
    
    private val authService: AuthService = NetworkClient.getAuthService()
    private val sharedPreferences: SharedPreferences = context.getSharedPreferences("auth", Context.MODE_PRIVATE)
    
    // 状态流
    private val _user = MutableStateFlow<User?>(null)
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)
    private val _isAuthenticated = MutableStateFlow(false)
    
    val user: StateFlow<User?> = _user
    val isLoading: StateFlow<Boolean> = _isLoading
    val error: StateFlow<String?> = _error
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated
    
    init {
        // 初始化时检查本地存储的认证状态
        checkAuthStatus()
    }
    
    /**
     * 检查认证状态
     */
    private fun checkAuthStatus() {
        val token = sharedPreferences.getString("token", null)
        val userId = sharedPreferences.getInt("userId", -1)
        val username = sharedPreferences.getString("username", null)
        val email = sharedPreferences.getString("email", null)
        val createdAt = sharedPreferences.getString("createdAt", null)
        
        if (token != null && userId != -1 && username != null && email != null && createdAt != null) {
            val savedUser = User(userId, username, email, token, createdAt)
            _user.value = savedUser
            _isAuthenticated.value = true
        }
    }
    
    /**
     * 用户注册
     */
    fun register(username: String, email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                val request = RegisterRequest(username, email, password)
                val response = authService.register(request).execute()
                
                if (response.isSuccessful) {
                    val authResponse = response.body()
                    if (authResponse?.success == true && authResponse.user != null) {
                        saveUser(authResponse.user)
                        _user.value = authResponse.user
                        _isAuthenticated.value = true
                    } else {
                        _error.value = authResponse?.message ?: "注册失败"
                    }
                } else {
                    _error.value = "注册失败，请检查网络连接"
                }
            } catch (e: Exception) {
                _error.value = "注册失败：${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * 用户登录
     */
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                val request = LoginRequest(email, password)
                val response = authService.login(request).execute()
                
                if (response.isSuccessful) {
                    val authResponse = response.body()
                    if (authResponse?.success == true && authResponse.user != null) {
                        saveUser(authResponse.user)
                        _user.value = authResponse.user
                        _isAuthenticated.value = true
                    } else {
                        _error.value = authResponse?.message ?: "登录失败"
                    }
                } else {
                    _error.value = "登录失败，请检查邮箱和密码"
                }
            } catch (e: Exception) {
                _error.value = "登录失败：${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * 用户登出
     */
    fun logout() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                val token = _user.value?.token
                if (token != null) {
                    val response = authService.logout(token).execute()
                    // 无论后端响应如何，都清除本地存储的用户信息
                }
                
                clearUser()
                _user.value = null
                _isAuthenticated.value = false
            } catch (e: Exception) {
                // 即使网络请求失败，也要清除本地存储的用户信息
                clearUser()
                _user.value = null
                _isAuthenticated.value = false
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * 保存用户信息到本地存储
     */
    private fun saveUser(user: User) {
        with(sharedPreferences.edit()) {
            putInt("userId", user.id)
            putString("username", user.username)
            putString("email", user.email)
            putString("token", user.token)
            putString("createdAt", user.createdAt)
            apply()
        }
    }
    
    /**
     * 清除本地存储的用户信息
     */
    private fun clearUser() {
        with(sharedPreferences.edit()) {
            clear()
            apply()
        }
    }
}
