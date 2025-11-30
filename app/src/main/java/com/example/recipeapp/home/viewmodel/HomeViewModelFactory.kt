package com.example.recipeapp.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.recipeapp.base.network.repo.CategoryRepo
import com.example.recipeapp.home.repo.MealRepositoryImpl

class HomeViewModelFactory (private val repository: MealRepositoryImpl, private val categoryRepo: CategoryRepo) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
                HomeViewModel(repository, categoryRepo) as T
            } else {
                throw IllegalArgumentException("ProductViewModel class doesn't exist")
            }

        }
    }
