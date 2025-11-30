package com.example.recipeapp.favourite

import com.example.recipeapp.favourite.database.FavouriteUserMeal

interface OnMealClickListener {
    fun onMealClick(favMeal: FavouriteUserMeal)

    fun navigateFromFavToDetails(favMeal: FavouriteUserMeal)
}