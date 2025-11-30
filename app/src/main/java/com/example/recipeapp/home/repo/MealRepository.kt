package com.example.recipeapp.home.repo

import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.base.network.dto.MyResponse
import com.example.recipeapp.favourite.database.FavouriteUserMeal



interface MealRepository {
    suspend fun getMealById(mealId: String): MyResponse
    suspend fun getAllMeals(randomChar: String): MyResponse
    suspend fun getRandomMeal(): MyResponse
    suspend fun insertFavouriteMeal(userMeal: FavouriteUserMeal)
    suspend fun deleteFavouriteMeal(userMeal: FavouriteUserMeal)
    suspend fun isMealExist(email: String , id : String) : Boolean
    suspend fun getAllFavouriteMeal(userEmail: String): List<FavouriteUserMeal>?
}

