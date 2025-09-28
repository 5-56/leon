package com.leonai.mobile.data.model

import kotlinx.serialization.Serializable

@Serializable
data class LeonResponse(
    val output: String,
    val type: String = "text",
    val skill: String? = null,
    val entities: Map<String, String>? = null,
    val confidence: Float? = null
)

@Serializable
data class LeonError(
    val message: String,
    val code: Int
)

@Serializable
data class LeonConfig(
    val timeZone: String,
    val telemetry: Boolean,
    val gpu: String,
    val graphicsComputeAPI: String,
    val totalVRAM: Long,
    val freeVRAM: Long,
    val usedVRAM: Long,
    val llm: String,
    val shouldWarmUpLLMDuties: Boolean,
    val isLLMActionRecognitionEnabled: Boolean,
    val isLLMNLGEnabled: Boolean,
    val stt: String,
    val tts: String,
    val mood: String,
    val version: String
)

@Serializable
data class ChatMessage(
    val id: String,
    val content: String,
    val isUser: Boolean,
    val timestamp: Long,
    val skill: String? = null,
    val type: String = "text"
)

@Serializable
data class Skill(
    val name: String,
    val description: String,
    val category: String,
    val version: String,
    val enabled: Boolean = true
)

@Serializable
data class TodoItem(
    val id: String,
    val text: String,
    val completed: Boolean,
    val listName: String,
    val createdAt: Long
)

@Serializable
data class TodoList(
    val name: String,
    val items: List<TodoItem>,
    val createdAt: Long
)