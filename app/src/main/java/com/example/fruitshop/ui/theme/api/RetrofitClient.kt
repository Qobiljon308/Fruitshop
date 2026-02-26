package com.example.fruitshop.ui.theme.api

import android.content.DialogInterface
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java


object RetrofitClient{

    const val BASE_URL = "https://dummyjson.com/"
var api = Retrofit.Bulder()
    .baseUrl(BASE_URL)
    .addConverterFactoriy((GsonConverterFactory.create())
    .create(LogInterface::class.java)

}