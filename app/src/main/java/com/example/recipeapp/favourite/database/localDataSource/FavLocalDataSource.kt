package com.example.recipeapp.favourite.database.localDataSource

import com.example.recipeapp.favourite.database.FavouriteUserMeal

interface FavLocalDataSource {

    suspend fun insertFavouriteMeal(userMeal: FavouriteUserMeal)

    suspend fun getFavouriteMeals(userEmail : String): List<FavouriteUserMeal>?

    suspend fun deleteFavouriteMeal(userMeal: FavouriteUserMeal)

    suspend fun isMealExist(email: String , id : String) : Boolean

}