package com.example.recipeapp.meal_details.view_model

import android.content.Context
import android.view.ContextThemeWrapper
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.R
import com.example.recipeapp.base.network.dto.MyResponse
import com.example.recipeapp.base.parce_data.Data
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.meal_details.repo.DetailsRepo
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MealDetailsViewModel(private val detailsRepo: DetailsRepo) : ViewModel() {

    private val _myMeal = MutableLiveData<MyResponse>()
    val myMeal : LiveData<MyResponse> = _myMeal


    suspend fun isMealExist(email: String, mealId: String): Boolean{
        val exist = viewModelScope.async(Dispatchers.IO) {
            detailsRepo.isMealExist(email, mealId)
        }
        return exist.await()
    }

    fun insertFavouriteMeal(meal: FavouriteUserMeal){
        viewModelScope.launch {
            detailsRepo.insertFavouriteMeal(meal)
        }
    }

    fun deleteFavouriteMeal(meal: FavouriteUserMeal){
        viewModelScope.launch {
            detailsRepo.deleteFavouriteMeal(meal)
        }
    }

    fun getMealById(id: String){
        viewModelScope.launch {
                _myMeal.postValue(detailsRepo.getMealById(id))
        }
    }


    fun getTruncatedText(text: String): String {
        val maxLines = 1
        return if (text.lines().size > maxLines) {
            text.lines().take(maxLines).joinToString("\n") + "..."
        } else {
            text
        }
    }

    fun getVideoIdFromURL(url: String): String {
        return url.substringAfter("=")
    }

    suspend fun onFavIconClicked(
        isFav: Boolean,
        mealData: Data,
        context: Context
    ): Boolean {
        val favMeal = FavouriteUserMeal(mealData)
        val completableDeferred = CompletableDeferred<Boolean>()

        withContext(Dispatchers.Main) {
            if (isFav) {
                val builder = MaterialAlertDialogBuilder(ContextThemeWrapper(context, R.style.Theme_RecipeApp))
                    .setTitle("Remove from favorites?")
                    .setMessage("Are you sure you want to remove this item from your favorites?")
                    .setPositiveButton("Yes") { dialog, _ ->
                        deleteFavouriteMeal(favMeal)
                        Toast.makeText(context, "Removed from favorites", Toast.LENGTH_SHORT).show()
                        completableDeferred.complete(true)
                        dialog.dismiss()
                    }
                    .setNegativeButton("No") { dialog, _ ->
                        completableDeferred.complete(false)
                        dialog.dismiss()
                    }
                builder.show()
            } else {
                insertFavouriteMeal(favMeal)
                Toast.makeText(context, "Added to favorites", Toast.LENGTH_SHORT).show()
                completableDeferred.complete(false)
            }
        }
        return completableDeferred.await()
    }

}