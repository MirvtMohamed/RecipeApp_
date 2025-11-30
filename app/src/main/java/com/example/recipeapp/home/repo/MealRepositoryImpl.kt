package com.example.recipeapp.home.repo

import com.example.recipeapp.base.network.RemoteDataSource
import com.example.recipeapp.base.network.dto.MyResponse
import com.example.recipeapp.favourite.database.FavouriteUserMeal

import com.example.recipeapp.favourite.database.localDataSource.FavLocalDataSourceImp


class MealRepositoryImpl(
    private val remoteDataSource: RemoteDataSource,
    private val favLocalDataSource: FavLocalDataSourceImp

) : MealRepository {
    override suspend fun getMealById(mealId: String): MyResponse {
        return remoteDataSource.getMealById(mealId)
    }

    override suspend fun getAllMeals(randomChar: String): MyResponse {
        return remoteDataSource.getMealsByChar(randomChar)
    }

    override suspend fun getRandomMeal(): MyResponse {
        return remoteDataSource.getSuggestMeal()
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