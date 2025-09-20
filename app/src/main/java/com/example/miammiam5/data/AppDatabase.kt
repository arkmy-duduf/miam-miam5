package com.example.miammiam5.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.miammiam5.data.dao.ItemDao

@Database(entities = [ItemEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
  abstract fun itemDao(): ItemDao

  companion object {
    @Volatile private var INSTANCE: AppDatabase? = null
    fun get(ctx: Context): AppDatabase =
      INSTANCE ?: synchronized(this) {
        Room.databaseBuilder(ctx, AppDatabase::class.java, "miam5.db")
          .fallbackToDestructiveMigration()
          .build()
          .also { INSTANCE = it }
      }
  }
}
