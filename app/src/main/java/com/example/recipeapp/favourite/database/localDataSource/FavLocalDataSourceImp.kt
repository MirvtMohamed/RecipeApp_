package com.example.recipeapp.favourite.database.localDataSource

import android.content.Context
import com.example.recipeapp.favourite.database.FavouriteDao
import com.example.recipeapp.favourite.database.FavouriteDatabase
import com.example.recipeapp.favourite.database.FavouriteUserMeal

class FavLocalDataSourceImp(context: Context): FavLocalDataSource {

    private var dao: FavouriteDao

    init {
        val db = FavouriteDatabase.getDatabase(context)
        dao = db.favouriteDao()
    }

    override suspend fun insertFavouriteMeal(userMeal: FavouriteUserMeal) {
        dao.insertFavouriteMeal(userMeal)
    }

    override suspend fun getFavouriteMeals(userEmail: String) = dao.getFavouriteMeals(userEmail)

    override suspend fun deleteFavouriteMeal(userMeal: FavouriteUserMeal) {
        dao.deleteFavouriteMeal(userMeal)
    }

    override suspend fun isMealExist(email: String, id: String) = dao.isMealExist(email, id)
}