package com.leonai.mobile.data.remote

import com.leonai.mobile.data.model.*
import retrofit2.http.*

interface LeonApiService {
    
    @GET("/api/v1/info")
    suspend fun getConfig(): LeonConfig
    
    @GET("/api/v1/skills")
    suspend fun getSkills(): List<Skill>
    
    @POST("/api/v1/chat")
    @Headers("Content-Type: application/json")
    suspend fun sendMessage(@Body request: ChatRequest): LeonResponse
    
    @GET("/api/action/utilities/date_time/current_time")
    suspend fun getCurrentTime(): String
    
    @GET("/api/action/weather/current")
    suspend fun getWeather(): String
    
    // Todo List endpoints
    @POST("/api/action/productivity/todo_list/create_list")
    suspend fun createTodoList(@Body request: CreateListRequest): String
    
    @GET("/api/action/productivity/todo_list/view_lists")
    suspend fun getTodoLists(): List<TodoList>
    
    @POST("/api/action/productivity/todo_list/add_todos")
    suspend fun addTodoToList(@Body request: AddTodoRequest): String
    
    // Game endpoints
    @GET("/api/action/games/akinator/setup")
    suspend fun startAkinator(): String
    
    @POST("/api/action/games/akinator/guess")
    suspend fun playAkinator(@Body request: AkinatorRequest): String
    
    // News endpoints
    @GET("/api/action/news/github_trends/run")
    suspend fun getGithubTrends(): String
    
    @GET("/api/action/news/product_hunt_trends/run")
    suspend fun getProductHuntTrends(): String
}

data class ChatRequest(
    val message: String,
    val sessionId: String? = null
)

data class CreateListRequest(
    val list: String
)

data class AddTodoRequest(
    val todos: String,
    val list: String
)

data class AkinatorRequest(
    val answer: String
)