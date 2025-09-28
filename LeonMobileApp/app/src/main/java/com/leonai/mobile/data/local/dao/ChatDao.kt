package com.leonai.mobile.data.local.dao

import androidx.room.*
import com.leonai.mobile.data.local.entity.ChatMessageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {
    
    @Query("SELECT * FROM chat_messages ORDER BY timestamp ASC")
    fun getAllMessages(): Flow<List<ChatMessageEntity>>
    
    @Query("SELECT * FROM chat_messages WHERE id = :id")
    suspend fun getMessageById(id: String): ChatMessageEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessageEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessages(messages: List<ChatMessageEntity>)
    
    @Update
    suspend fun updateMessage(message: ChatMessageEntity)
    
    @Delete
    suspend fun deleteMessage(message: ChatMessageEntity)
    
    @Query("DELETE FROM chat_messages WHERE id = :id")
    suspend fun deleteMessageById(id: String)
    
    @Query("DELETE FROM chat_messages")
    suspend fun clearAllMessages()
    
    @Query("SELECT * FROM chat_messages WHERE isUser = :isUser ORDER BY timestamp ASC")
    fun getMessagesByUser(isUser: Boolean): Flow<List<ChatMessageEntity>>
    
    @Query("SELECT * FROM chat_messages WHERE skill = :skill ORDER BY timestamp ASC")
    fun getMessagesBySkill(skill: String): Flow<List<ChatMessageEntity>>
}