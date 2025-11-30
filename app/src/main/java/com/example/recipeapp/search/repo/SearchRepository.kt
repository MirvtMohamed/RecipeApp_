package com.example.recipeapp.search.repo
import com.example.recipeapp.base.network.dto.MyResponse
import com.example.recipeapp.favourite.database.FavouriteUserMeal

interface SearchRepository {
    suspend fun searchForMeals(name: String) : MyResponse
    suspend fun isMealExist(email: String, mealId: String): Boolean
    suspend fun insertFavouriteMeal(meal: FavouriteUserMeal)
    suspend fun deleteFavouriteMeal(meal: FavouriteUserMeal)
    suspend fun getAllFavouriteMeal(userEmail: String): List<FavouriteUserMeal>?
}