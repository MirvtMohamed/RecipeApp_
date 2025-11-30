package com.example.recipeapp.base.network

import com.example.recipeapp.base.network.dto.CategoryMealResponse
import com.example.recipeapp.base.network.dto.CategoryResponse
import com.example.recipeapp.base.network.dto.MyResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface APIService {

    @GET("random.php")
    suspend fun getSuggestMeal(): MyResponse

    @GET("search.php") // becomes search.php?f=query
    suspend fun getMealsByChar(@Query("f") mealChar: String): MyResponse

    @GET("search.php") // becomes search.php?s=query
    suspend fun searchForMeals(@Query("s") mealName: String): MyResponse

    @GET("lookup.php")
    suspend fun getMealById(@Query("i") id: String): MyResponse

    @GET("categories.php")
    suspend fun getAllCategories(): CategoryResponse

    @GET("filter.php")
    suspend fun getAllMealsByCategory(@Query("c") category: String): CategoryMealResponse
}