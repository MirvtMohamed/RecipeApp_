package com.example.recipeapp.base.database.localDataSource

import com.example.recipeapp.base.database.User

interface LocalDataSource {

    suspend  fun addUser(user: User)

    suspend fun getUser(email: String): User

    suspend fun isUserExist(email: String) : Boolean

}