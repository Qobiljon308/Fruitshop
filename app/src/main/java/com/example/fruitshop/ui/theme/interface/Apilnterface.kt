package com.example.fruitshop.ui.theme.`interface`

import retrofit2.http.POST
import retrofit2.http.Body
import com.example.fruitshop.ui.theme.model.UserLogin
import com.example.fruitshop.ui.theme.model.UserInfo

interface LoginInterface{
    @POST("auth/login")
    suspend fun Login(@Body user: UserLogin): UserInfo
}