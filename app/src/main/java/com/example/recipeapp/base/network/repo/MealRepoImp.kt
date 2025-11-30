package com.example.recipeapp.base.network.repo

import com.example.recipeapp.base.network.RemoteDataSource

class MealRepoImp(private val remoteDataSource: RemoteDataSource): MealRepo {

    override suspend fun getMealsByChar(mealChar: String) = remoteDataSource.getMealsByChar(mealChar)

    override suspend fun searchForMeals(mealName: String) = remoteDataSource.searchForMeals(mealName)

    override suspend fun getSuggestMeal() = remoteDataSource.getSuggestMeal()

}