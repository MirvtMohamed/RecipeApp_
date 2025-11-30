package com.example.recipeapp.base.network.repo

import com.example.recipeapp.base.network.dto.Category
import com.example.recipeapp.base.network.dto.CategoryMeal

interface CategoryRepo {
    suspend fun getAllCategories(): List<Category>

    suspend fun getAllMealsByCategory(category: String): List<CategoryMeal>
}