package com.example.recipeapp.authentication.login.LoginViewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.recipeapp.base.database.repo.UserRepoImp

class ViewModelLoginFactory(
    private val repo: UserRepoImp,
    private val context: Context
) : ViewModelProvider.Factory {//mina
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ViewModelLogin::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ViewModelLogin(repo , context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}