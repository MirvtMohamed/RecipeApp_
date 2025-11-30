package com.example.recipeapp.base.network.repo

import com.example.recipeapp.base.network.RemoteDataSource
import com.example.recipeapp.base.network.dto.Category
import com.example.recipeapp.base.network.dto.CategoryMeal
import com.example.recipeapp.base.network.dto.CategoryMealResponse

class CategoryRepoImpl(private val remoteDataSource: RemoteDataSource) : CategoryRepo {
    override suspend fun getAllCategories(): List<Category> {
        return remoteDataSource.getAllCategories().categories
    }

    override suspend fun getAllMealsByCategory(category: String): List<CategoryMeal> {
        return remoteDataSource.getAllMealsByCategory(category).meals
    }
}