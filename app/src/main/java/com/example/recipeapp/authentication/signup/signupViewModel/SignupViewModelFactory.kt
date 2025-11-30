package com.example.recipeapp.authentication.signup.signupViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.recipeapp.base.database.repo.UserRepoImp


class SignupViewModelFactory(private val repository: UserRepoImp) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(SignupViewModel::class.java)) {
            SignupViewModel(repository) as T
        } else {
            throw IllegalArgumentException("ProductViewModel class doesn't exist")
        }

    }
}