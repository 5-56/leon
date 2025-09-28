package com.leonai.mobile.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.leonai.mobile.data.model.ChatMessage

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey
    val id: String,
    val content: String,
    val isUser: Boolean,
    val timestamp: Long,
    val skill: String? = null,
    val type: String = "text"
) {
    fun toChatMessage(): ChatMessage {
        return ChatMessage(
            id = id,
            content = content,
            isUser = isUser,
            timestamp = timestamp,
            skill = skill,
            type = type
        )
    }
    
    companion object {
        fun fromChatMessage(message: ChatMessage): ChatMessageEntity {
            return ChatMessageEntity(
                id = message.id,
                content = message.content,
                isUser = message.isUser,
                timestamp = message.timestamp,
                skill = message.skill,
                type = message.type
            )
        }
    }
}