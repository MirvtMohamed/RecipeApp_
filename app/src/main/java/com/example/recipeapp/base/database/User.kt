package com.example.recipeapp.base.database
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "Users", indices = [Index(value = ["email", "id"], unique = true)])
data class User(
    val email: String,
    val password: String,
    val userName: String
) {
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0
}