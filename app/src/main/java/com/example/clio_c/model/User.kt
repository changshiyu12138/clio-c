package com.example.clio_c.model

/**
 * 用户模型
 */
data class User(
    val id: Int,
    val username: String,
    val email: String,
    val token: String,
    val createdAt: String
)

/**
 * 登录请求
 */
data class LoginRequest(
    val email: String,
    val password: String
)

/**
 * 注册请求
 */
data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

/**
 * 认证响应
 */
data class AuthResponse(
    val success: Boolean,
    val user: User,
    val message: String?
)
