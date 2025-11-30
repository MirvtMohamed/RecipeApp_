package com.example.recipeapp.base.network

import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitHelper {
    private val gson = GsonBuilder().serializeNulls().create()
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://themealdb.com/api/json/v1/1/")
        .addConverterFactory(GsonConverterFactory.create(gson))
        .build()
    val retrofitService: APIService by lazy {
        retrofit.create(APIService::class.java)
    }
}