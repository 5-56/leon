package com.leonai.mobile.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import com.leonai.mobile.data.local.dao.ChatDao
import com.leonai.mobile.data.local.dao.TodoDao
import com.leonai.mobile.data.local.entity.ChatMessageEntity
import com.leonai.mobile.data.local.entity.TodoEntity

@Database(
    entities = [ChatMessageEntity::class, TodoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LeonDatabase : RoomDatabase() {
    
    abstract fun chatDao(): ChatDao
    abstract fun todoDao(): TodoDao
    
    companion object {
        @Volatile
        private var INSTANCE: LeonDatabase? = null
        
        fun getDatabase(context: Context): LeonDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LeonDatabase::class.java,
                    "leon_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}