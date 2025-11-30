package com.example.recipeapp.favourite.database
import androidx.room.Entity
import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.base.parce_data.Data


@Entity(tableName = "user_meal", primaryKeys = ["userEmail", "mealId"])
data class FavouriteUserMeal (
    val userEmail: String,
    val mealId: String,
    val title: String,
    val area: String,
    val category: String,
    val image: String,
    val instructions: String,
    val strYoutube: String
){
    constructor(mealData: Data) : this(mealData.userEmail, mealData.mealId, mealData.title,
        mealData.area, mealData.category, mealData.image, mealData.instructions, mealData.strYoutube)

    constructor(userEmail: String, meal: Meal) : this(userEmail, meal.idMeal, meal.strMeal,
        meal.strArea, meal.strCategory, meal.strMealThumb, meal.strInstructions, meal.strYoutube)

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as FavouriteUserMeal

        if (userEmail != other.userEmail) return false
        if (mealId != other.mealId) return false

        return true
    }

    override fun hashCode(): Int {
        var result = userEmail.hashCode()
        result = 31 * result + mealId.hashCode()
        return result
    }
}