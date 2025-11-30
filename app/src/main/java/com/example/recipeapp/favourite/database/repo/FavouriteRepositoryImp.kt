package com.example.recipeapp.favourite.database.repo

import com.example.recipeapp.base.network.RetrofitHelper
import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.favourite.database.localDataSource.FavLocalDataSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FavouriteRepositoryImp(private val local: FavLocalDataSource) : FavouriteRepository {

    suspend fun getMealById(id: String): List<Meal>? {
        val response = RetrofitHelper.retrofitService.getMealById(id)
        return response.meals
    }

    override suspend fun insertFavouriteMeal(userMeal: FavouriteUserMeal) {
        withContext(Dispatchers.IO) {
            local.insertFavouriteMeal(userMeal)
        }
    }

    override suspend fun deleteFavouriteMeal(userMeal: FavouriteUserMeal) {
        withContext(Dispatchers.IO) {
            local.deleteFavouriteMeal(userMeal)
        }
    }

    override suspend fun isMealExist(email: String, id: String): Boolean {
        return withContext(Dispatchers.IO) {
            local.isMealExist(email, id)
        }
    }

    override suspend fun getFavouriteMeals(userEmail: String): List<FavouriteUserMeal>? {
        return withContext(Dispatchers.IO) {
            local.getFavouriteMeals(userEmail)
        }
    }
}