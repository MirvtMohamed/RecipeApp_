package com.example.recipeapp.favourite.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [FavouriteUserMeal::class], version = 1)
abstract class FavouriteDatabase : RoomDatabase(){
    abstract fun favouriteDao(): FavouriteDao
    companion object {
        @Volatile
        private var INSTANCE: FavouriteDatabase? = null

        fun getDatabase(context: Context): FavouriteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FavouriteDatabase::class.java,
                    "favourite_Database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }


}