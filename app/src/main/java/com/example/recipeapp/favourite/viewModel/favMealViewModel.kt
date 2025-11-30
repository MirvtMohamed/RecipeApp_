package com.example.recipeapp.favourite.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.favourite.database.repo.FavouriteRepositoryImp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class favMealViewModel(private val repository: FavouriteRepositoryImp): ViewModel() {
    private val _isExist = MutableLiveData<Boolean>()
    val isExist: LiveData<Boolean> = _isExist

    private val _favMeals = MutableLiveData<List<FavouriteUserMeal>>()
    val favMeals: LiveData<List<FavouriteUserMeal>> = _favMeals

    fun insertFavouriteMeal(userMeal: FavouriteUserMeal) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertFavouriteMeal(userMeal)
        }
    }

    fun deleteFavouriteMeal(userMeal: FavouriteUserMeal) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteFavouriteMeal(userMeal)
            _favMeals.postValue(repository.getFavouriteMeals(userMeal.userEmail))
        }
    }

    fun isMealExist(email: String, id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _isExist.postValue(repository.isMealExist(email, id))
        }
    }

    fun getFavouriteMeals(userEmail: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _favMeals.postValue(repository.getFavouriteMeals(userEmail))
        }
    }
}