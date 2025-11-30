package com.example.recipeapp.base.parce_data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Data(
    val userEmail: String,
    val mealId: String,
    val title: String,
    val area: String,
    val category: String,
    val image: String,
    val instructions: String,
    val strYoutube: String
) : Parcelable