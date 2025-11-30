package com.example.recipeapp.search.viewModels
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.base.network.dto.MyResponse
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.search.repo.SearchRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class SearchViewModel(private val searchRepository: SearchRepository) : ViewModel(){
    private val _response = MutableLiveData<MyResponse>()
    val myResponse: LiveData<MyResponse> = _response

    private val _favMealsList = MutableLiveData<List<FavouriteUserMeal>>()
    val favMealsList: LiveData<List<FavouriteUserMeal>> = _favMealsList

    fun searchForMeal(name: String){
        viewModelScope.launch {
            _response.postValue(searchRepository.searchForMeals(name))
        }
    }

    suspend fun isMealExist(email: String, mealId: String): Boolean {
        val isMealFav = viewModelScope.async(Dispatchers.IO) {
            searchRepository.isMealExist(email, mealId)
        }
        return isMealFav.await()
    }

    fun deleteFavouriteMeal(meal: FavouriteUserMeal) {
        viewModelScope.launch {
            searchRepository.deleteFavouriteMeal(meal)
            _favMealsList.postValue(searchRepository.getAllFavouriteMeal(meal.userEmail))
        }
    }

    fun insertFavouriteMeal(meal: FavouriteUserMeal) {
        viewModelScope.launch {
            searchRepository.insertFavouriteMeal(meal)
            _favMealsList.postValue(searchRepository.getAllFavouriteMeal(meal.userEmail))
        }
    }

    fun getAllFavouriteMeal(userEmail: String){
        viewModelScope.launch {
            _favMealsList.postValue(searchRepository.getAllFavouriteMeal(userEmail))
        }
    }
}