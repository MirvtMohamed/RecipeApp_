package com.example.recipeapp.base.database.repo

import com.example.recipeapp.base.database.User
import com.example.recipeapp.base.database.localDataSource.LocalDataSource

class UserRepoImp(private val local: LocalDataSource) : UserRepo {

    override suspend fun addUser(user: User) {
        local.addUser(user)
    }

    override suspend fun getUser(email: String): User {
        return local.getUser(email)
    }

    override suspend fun isUserExist(email: String): Boolean {
        return local.isUserExist(email)
    }

}