package com.example.recipeapp.search.adapters
import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.favourite.database.FavouriteUserMeal

interface OnMealInteractionListener {
    fun onFavIconClicked(favouriteUserMeal: FavouriteUserMeal, isFav: Boolean)
    fun navigateToDetails(meal: Meal)
}