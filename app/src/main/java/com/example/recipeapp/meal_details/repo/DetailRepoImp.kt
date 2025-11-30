package com.example.recipeapp.meal_details.repo

import com.example.recipeapp.base.network.RemoteDataSource
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.favourite.database.localDataSource.FavLocalDataSource

class DetailRepoImp(
    private val favLocalDataSource: FavLocalDataSource,
    private val remoteDataSource: RemoteDataSource
) : DetailsRepo {

    override suspend fun isMealExist(email: String, mealId: String) = favLocalDataSource.isMealExist(email, mealId)

    override suspend fun insertFavouriteMeal(meal: FavouriteUserMeal) {
        favLocalDataSource.insertFavouriteMeal(meal)
    }

    override suspend fun deleteFavouriteMeal(meal: FavouriteUserMeal) {
        favLocalDataSource.deleteFavouriteMeal(meal)
    }

    override suspend fun getMealById(id: String) = remoteDataSource.getMealById(id)

}