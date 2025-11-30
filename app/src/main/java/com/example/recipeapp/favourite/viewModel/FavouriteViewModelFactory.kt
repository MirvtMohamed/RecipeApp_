package com.example.recipeapp.favourite.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.recipeapp.favourite.database.repo.FavouriteRepositoryImp

class FavouriteViewModelFactory(private val repository: FavouriteRepositoryImp) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(favMealViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return favMealViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}