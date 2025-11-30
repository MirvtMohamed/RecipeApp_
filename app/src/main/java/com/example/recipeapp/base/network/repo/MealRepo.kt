package com.example.recipeapp.base.network.repo

import com.example.recipeapp.base.network.dto.MyResponse

interface MealRepo {

    suspend fun getMealsByChar(mealChar: String): MyResponse

    suspend fun searchForMeals(mealName: String): MyResponse

    suspend fun getSuggestMeal(): MyResponse

}