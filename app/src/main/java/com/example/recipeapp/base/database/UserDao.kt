package com.example.recipeapp.base.database
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {
    @Insert
    suspend fun addUser(user: User)

    @Query("SELECT * FROM Users WHERE email = :email")
    fun getUser(email: String) : User

    @Query("SELECT EXISTS (SELECT * FROM Users WHERE email = :email)")
    fun isUserExist(email: String) : Boolean
}