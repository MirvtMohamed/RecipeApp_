package com.example.recipeapp.favourite.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

//import retrofit2.http.Query

@Dao
interface FavouriteDao {
    @Insert
    suspend fun insertFavouriteMeal(userMeal: FavouriteUserMeal)

    @Query("SELECT * FROM user_meal WHERE userEmail = :userEmail")
    suspend fun getFavouriteMeals(userEmail : String): List<FavouriteUserMeal>?

    @Delete
    suspend fun deleteFavouriteMeal(userMeal: FavouriteUserMeal)

    @Query("SELECT EXISTS (SELECT * FROM user_meal WHERE userEmail = :email AND mealId = :id)")
    fun isMealExist(email: String , id : String) : Boolean
}