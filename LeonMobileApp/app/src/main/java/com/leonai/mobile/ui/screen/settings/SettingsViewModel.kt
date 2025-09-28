package com.leonai.mobile.ui.screen.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leonai.mobile.data.repository.LeonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: LeonRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()
    
    init {
        loadSettings()
    }
    
    private fun loadSettings() {
        // Load settings from preferences or repository
        _uiState.value = _uiState.value.copy(
            serverUrl = "http://localhost:1337",
            isConnected = true,
            voiceEnabled = true,
            ttsEnabled = true,
            offlineMode = false,
            appVersion = "1.0.0"
        )
    }
    
    fun toggleVoice() {
        _uiState.value = _uiState.value.copy(
            voiceEnabled = !_uiState.value.voiceEnabled
        )
    }
    
    fun toggleTTS() {
        _uiState.value = _uiState.value.copy(
            ttsEnabled = !_uiState.value.ttsEnabled
        )
    }
    
    fun toggleOfflineMode() {
        _uiState.value = _uiState.value.copy(
            offlineMode = !_uiState.value.offlineMode
        )
    }
    
    fun clearChatHistory() {
        viewModelScope.launch {
            repository.clearChatHistory()
        }
    }
    
    fun updateServerUrl(url: String) {
        _uiState.value = _uiState.value.copy(serverUrl = url)
    }
}

data class SettingsUiState(
    val serverUrl: String = "",
    val isConnected: Boolean = false,
    val voiceEnabled: Boolean = true,
    val ttsEnabled: Boolean = true,
    val offlineMode: Boolean = false,
    val appVersion: String = "1.0.0"
)