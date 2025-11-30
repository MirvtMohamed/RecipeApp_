package com.example.recipeapp.base.database.localDataSource

import android.content.Context
import com.example.recipeapp.base.database.User
import com.example.recipeapp.base.database.UserDao
import com.example.recipeapp.base.database.UserDatabase

class LocalDataSourceImp(context: Context) : LocalDataSource {

    private var dao: UserDao

    init {
        val db = UserDatabase.getInstance(context)
        dao = db.userDoa()
    }
    override suspend fun addUser(user: User) {
        dao.addUser(user)
    }

    override suspend fun getUser(email: String): User {
        return  dao.getUser(email)
    }

    override suspend fun isUserExist(email: String): Boolean {
        return dao.isUserExist(email)
    }

}