package com.leonai.mobile.ui.screen.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leonai.mobile.data.model.ChatMessage
import com.leonai.mobile.data.repository.LeonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: LeonRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()
    
    init {
        loadChatHistory()
    }
    
    private fun loadChatHistory() {
        viewModelScope.launch {
            repository.getChatHistory().collect { messages ->
                _uiState.value = _uiState.value.copy(messages = messages)
            }
        }
    }
    
    fun sendMessage(message: String) {
        if (message.isBlank()) return
        
        viewModelScope.launch {
            // Add user message to UI
            val userMessage = ChatMessage(
                id = UUID.randomUUID().toString(),
                content = message,
                isUser = true,
                timestamp = System.currentTimeMillis()
            )
            
            _uiState.value = _uiState.value.copy(
                messages = _uiState.value.messages + userMessage,
                isLoading = true
            )
            
            // Save user message
            repository.saveMessage(userMessage)
            
            try {
                // Send to Leon API
                val result = repository.sendMessage(message)
                result.fold(
                    onSuccess = { response ->
                        val leonMessage = ChatMessage(
                            id = UUID.randomUUID().toString(),
                            content = response.output,
                            isUser = false,
                            timestamp = System.currentTimeMillis(),
                            skill = response.skill
                        )
                        
                        _uiState.value = _uiState.value.copy(
                            messages = _uiState.value.messages + leonMessage,
                            isLoading = false
                        )
                        
                        repository.saveMessage(leonMessage)
                    },
                    onFailure = { error ->
                        val errorMessage = ChatMessage(
                            id = UUID.randomUUID().toString(),
                            content = "Sorry, I encountered an error: ${error.message}",
                            isUser = false,
                            timestamp = System.currentTimeMillis()
                        )
                        
                        _uiState.value = _uiState.value.copy(
                            messages = _uiState.value.messages + errorMessage,
                            isLoading = false
                        )
                        
                        repository.saveMessage(errorMessage)
                    }
                )
            } catch (e: Exception) {
                val errorMessage = ChatMessage(
                    id = UUID.randomUUID().toString(),
                    content = "Sorry, I'm having trouble connecting. Please check your internet connection.",
                    isUser = false,
                    timestamp = System.currentTimeMillis()
                )
                
                _uiState.value = _uiState.value.copy(
                    messages = _uiState.value.messages + errorMessage,
                    isLoading = false
                )
                
                repository.saveMessage(errorMessage)
            }
        }
    }
    
    fun startVoiceInput() {
        _uiState.value = _uiState.value.copy(isRecording = true)
        // Voice input logic would be implemented here
        // For now, we'll simulate voice input
        viewModelScope.launch {
            kotlinx.coroutines.delay(2000) // Simulate recording time
            _uiState.value = _uiState.value.copy(isRecording = false)
            // In a real implementation, this would process the voice input
        }
    }
    
    fun clearChat() {
        viewModelScope.launch {
            repository.clearChatHistory()
            _uiState.value = _uiState.value.copy(messages = emptyList())
        }
    }
}

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val isLoading: Boolean = false,
    val isRecording: Boolean = false
)