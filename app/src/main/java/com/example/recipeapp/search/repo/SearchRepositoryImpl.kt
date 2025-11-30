package com.example.recipeapp.search.repo

import com.example.recipeapp.base.network.RemoteDataSource
import com.example.recipeapp.base.network.dto.MyResponse
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.favourite.database.localDataSource.FavLocalDataSource

class SearchRepositoryImpl(
    private val remoteDataSource: RemoteDataSource,
    private val favLocalDataSource: FavLocalDataSource
) : SearchRepository {
    override suspend fun searchForMeals(name: String): MyResponse {
        return remoteDataSource.searchForMeals(name)
    }

    override suspend fun isMealExist(email: String, mealId: String): Boolean {
        return favLocalDataSource.isMealExist(email, mealId)
    }

    override suspend fun insertFavouriteMeal(meal: FavouriteUserMeal) {
        favLocalDataSource.insertFavouriteMeal(meal)
    }

    override suspend fun deleteFavouriteMeal(meal: FavouriteUserMeal) {
        favLocalDataSource.deleteFavouriteMeal(meal)
    }

    override suspend fun getAllFavouriteMeal(userEmail: String): List<FavouriteUserMeal>? {
        return favLocalDataSource.getFavouriteMeals(userEmail)
    }
}