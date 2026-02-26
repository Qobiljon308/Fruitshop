package com.example.fruitshop.ui.theme.`interface`

import retrofit2.http.POST
import retrofit2.http.Body


interface LoginInterface{
    @POST("auth/login")
    suspend fun Login(@Body user: UserLogin): UserInfo
}