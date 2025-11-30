package com.example.recipeapp.home.adapters

import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.favourite.database.FavouriteUserMeal

interface OnMealInteractionListener {
    suspend fun onFavIconClicked(favouriteUserMeal: FavouriteUserMeal, isFav: Boolean): Boolean
    fun navigateToDetails(meal: Meal)
}