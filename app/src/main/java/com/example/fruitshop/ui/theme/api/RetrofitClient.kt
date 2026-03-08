package com.example.fruitshop.ui.theme.api

import com.example.fruitshop.ui.theme.`interface`.LoginInterface
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java


object RetrofitClient{

    const val BASE_URL = "https://dummyjson.com/"

    var api = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(LoginInterface::class.java)



}