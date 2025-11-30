package com.example.recipeapp.authentication.signup.signupViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.authentication.AuthActivity
import com.example.recipeapp.base.database.User
import com.example.recipeapp.base.database.repo.UserRepoImp
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SignupViewModel(private val repo: UserRepoImp) : ViewModel() {

    private val _isUserExists = MutableLiveData<Boolean>()
    val isUserExists: LiveData<Boolean> = _isUserExists

    fun addUser(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            repo.addUser(user)
        }
    }

    fun isUserExist(email: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val response = repo.isUserExist(email)
            _isUserExists.postValue(response)
        }
    }

    fun isValidEmail(email: String): Boolean {
        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z]+(\\.[A-Za-z]+)+$"
        return email.matches(emailRegex.toRegex())
    }

    fun isValidPassword(password: String): Boolean {
        val passwordRegex = "^(?=.*\\p{Punct})(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?!.*\\s).{6,}$"
        return password.matches(passwordRegex.toRegex())
    }
}