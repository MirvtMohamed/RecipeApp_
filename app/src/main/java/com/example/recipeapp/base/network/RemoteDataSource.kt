package com.example.recipeapp.base.network

import com.example.recipeapp.base.network.dto.CategoryMealResponse
import com.example.recipeapp.base.network.dto.CategoryResponse
import com.example.recipeapp.base.network.dto.MyResponse
import retrofit2.http.Query

interface RemoteDataSource {

    suspend fun getMealsByChar(mealChar: String): MyResponse

    suspend fun searchForMeals(mealName: String): MyResponse

    suspend fun getSuggestMeal(): MyResponse

    suspend fun getMealById(id: String): MyResponse

    suspend fun getAllCategories(): CategoryResponse

    suspend fun getAllMealsByCategory(category: String): CategoryMealResponse
}