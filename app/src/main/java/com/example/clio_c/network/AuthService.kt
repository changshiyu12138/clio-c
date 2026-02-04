package com.example.clio_c.network

import com.example.clio_c.model.AuthResponse
import com.example.clio_c.model.LoginRequest
import com.example.clio_c.model.RegisterRequest
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * 用户认证服务接口
 */
interface AuthService {
    
    /**
     * 用户注册
     * @param registerRequest 注册信息
     */
    @POST("/api/auth/register")
    fun register(@Body registerRequest: RegisterRequest): Call<AuthResponse>
    
    /**
     * 用户登录
     * @param loginRequest 登录信息
     */
    @POST("/api/auth/login")
    fun login(@Body loginRequest: LoginRequest): Call<AuthResponse>
    
    /**
     * 用户登出
     * @param token 认证令牌
     */
    @GET("/api/auth/logout")
    fun logout(@Query("token") token: String): Call<AuthResponse>
    
    /**
     * 验证令牌
     * @param token 认证令牌
     */
    @GET("/api/auth/verify")
    fun verifyToken(@Query("token") token: String): Call<AuthResponse>
}
