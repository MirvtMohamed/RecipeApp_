package com.example.recipeapp.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.base.network.dto.Category
import com.example.recipeapp.base.network.dto.CategoryMeal
import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.base.network.dto.MyResponse
import com.example.recipeapp.base.network.repo.CategoryRepo
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.home.repo.MealRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class HomeViewModel(
    private val mealRepository: MealRepository,
    private val categoryRepo: CategoryRepo
) : ViewModel() {
    private val _mealList = MutableLiveData<List<Meal>>()
    val mealList: LiveData<List<Meal>> = _mealList

    private val _randomMealList = MutableLiveData<List<Meal>>()
    val randomMealList: LiveData<List<Meal>> = _randomMealList

    private val _response = MutableLiveData<MyResponse>()
    val myResponse: LiveData<MyResponse> = _response

    private val _categoryList = MutableLiveData<List<Category>>()
    val categoryList: LiveData<List<Category>> = _categoryList

    private val _categoryMealList = MutableLiveData<List<CategoryMeal>>()
    val categoryMealList: LiveData<List<CategoryMeal>> = _categoryMealList

    private val _favMealsList = MutableLiveData<List<FavouriteUserMeal>>()
    val favMealsList: LiveData<List<FavouriteUserMeal>> = _favMealsList

    fun getMealsList(randomChar: String) {
        viewModelScope.launch {
            val response = mealRepository.getAllMeals(randomChar)
            _mealList.postValue(response.meals)
        }
    }

    fun getRandomMeal() {
        viewModelScope.launch {
            val response = mealRepository.getRandomMeal()
            _randomMealList.postValue(response.meals)
        }
    }

    suspend fun isMealExist(email: String, mealId: String): Boolean {
        val isMealFav = viewModelScope.async(Dispatchers.IO) {
            mealRepository.isMealExist(email, mealId)
        }
        return isMealFav.await()
    }

    fun deleteFavouriteMeal(meal: FavouriteUserMeal) {
        viewModelScope.launch {
            mealRepository.deleteFavouriteMeal(meal)
        }
    }

    fun insertFavouriteMeal(meal: FavouriteUserMeal) {
        viewModelScope.launch {
            mealRepository.insertFavouriteMeal(meal)
        }
    }

    fun getAllFavouriteMeal(userEmail: String) {
        viewModelScope.launch {
            _favMealsList.postValue(mealRepository.getAllFavouriteMeal(userEmail))
        }
    }

    fun getAllCategories() {
        viewModelScope.launch {
            _categoryList.postValue(categoryRepo.getAllCategories())
        }
    }

    fun getAllMealsByCategory(category: String) {
        viewModelScope.launch {
            _categoryMealList.postValue(categoryRepo.getAllMealsByCategory(category))
        }
    }

    fun convertToMealList(categoryMealList: List<CategoryMeal>) {
        viewModelScope.launch {
            val convertedMealList: List<Meal> = mutableListOf()
            for (categoryMeal in categoryMealList) {
                (convertedMealList as MutableList<Meal>)
                    .add(mealRepository.getMealById(categoryMeal.idMeal).meals[0])
            }

            _mealList.postValue(convertedMealList)
        }
    }
}
