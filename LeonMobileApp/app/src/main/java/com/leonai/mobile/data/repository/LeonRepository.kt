package com.leonai.mobile.data.repository

import com.leonai.mobile.data.local.LeonDatabase
import com.leonai.mobile.data.model.*
import com.leonai.mobile.data.remote.LeonApiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LeonRepository @Inject constructor(
    private val apiService: LeonApiService,
    private val database: LeonDatabase
) {
    
    suspend fun sendMessage(message: String): Result<LeonResponse> {
        return try {
            val response = apiService.sendMessage(message)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getConfig(): Result<LeonConfig> {
        return try {
            val config = apiService.getConfig()
            Result.success(config)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getSkills(): Result<List<Skill>> {
        return try {
            val skills = apiService.getSkills()
            Result.success(skills)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getChatHistory(): Flow<List<ChatMessage>> {
        return database.chatDao().getAllMessages()
    }
    
    suspend fun saveMessage(message: ChatMessage) {
        database.chatDao().insertMessage(message)
    }
    
    suspend fun clearChatHistory() {
        database.chatDao().clearAllMessages()
    }
    
    // Todo List functions
    suspend fun createTodoList(name: String): Result<String> {
        return try {
            val response = apiService.createTodoList(name)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getTodoLists(): Result<List<TodoList>> {
        return try {
            val lists = apiService.getTodoLists()
            Result.success(lists)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun addTodoToList(listName: String, todoText: String): Result<String> {
        return try {
            val response = apiService.addTodoToList(listName, todoText)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // Game functions
    suspend fun startAkinator(): Result<String> {
        return try {
            val response = apiService.startAkinator()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun playAkinator(answer: String): Result<String> {
        return try {
            val response = apiService.playAkinator(answer)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // Utility functions
    suspend fun getCurrentTime(): Result<String> {
        return try {
            val response = apiService.getCurrentTime()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getWeather(): Result<String> {
        return try {
            val response = apiService.getWeather()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}