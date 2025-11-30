package com.example.recipeapp.base.network

import com.example.recipeapp.base.network.dto.CategoryMealResponse
import com.example.recipeapp.base.network.dto.CategoryResponse
import com.example.recipeapp.base.network.dto.MyResponse

object APIClient: RemoteDataSource {

    override suspend fun getMealsByChar(mealChar: String): MyResponse {
        return RetrofitHelper.retrofitService.getMealsByChar(mealChar)
    }

    override suspend fun searchForMeals(mealName: String): MyResponse {
        return RetrofitHelper.retrofitService.searchForMeals(mealName)
    }

    override suspend fun getSuggestMeal(): MyResponse {
        return RetrofitHelper.retrofitService.getSuggestMeal()
    }

    override suspend fun getMealById(id: String): MyResponse {
        return RetrofitHelper.retrofitService.getMealById(id)
    }

    override suspend fun getAllCategories(): CategoryResponse {
        return RetrofitHelper.retrofitService.getAllCategories()
    }

    override suspend fun getAllMealsByCategory(category: String): CategoryMealResponse {
        return RetrofitHelper.retrofitService.getAllMealsByCategory(category)
    }
}