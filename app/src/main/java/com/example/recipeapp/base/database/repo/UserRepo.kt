package com.example.recipeapp.base.database.repo

import com.example.recipeapp.base.database.User

interface UserRepo {

    suspend fun addUser(user: User)

    suspend fun getUser(email: String) : User

    suspend fun isUserExist(email: String) : Boolean

}