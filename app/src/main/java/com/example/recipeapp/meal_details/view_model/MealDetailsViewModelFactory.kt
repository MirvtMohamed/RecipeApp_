package com.example.recipeapp.meal_details.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.recipeapp.meal_details.repo.DetailsRepo

class MealDetailsViewModelFactory(private val detailsRepo: DetailsRepo): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MealDetailsViewModel::class.java)){
            return MealDetailsViewModel(detailsRepo) as T
        }
        else{
            throw IllegalArgumentException("The modelClass isn't type of MealDetailsViewModel")
        }
    }
}