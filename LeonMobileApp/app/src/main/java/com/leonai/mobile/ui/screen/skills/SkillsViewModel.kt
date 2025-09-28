package com.leonai.mobile.ui.screen.skills

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leonai.mobile.data.model.Skill
import com.leonai.mobile.data.repository.LeonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SkillsViewModel @Inject constructor(
    private val repository: LeonRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(SkillsUiState())
    val uiState: StateFlow<SkillsUiState> = _uiState.asStateFlow()
    
    init {
        loadSkills()
    }
    
    private fun loadSkills() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            repository.getSkills().fold(
                onSuccess = { skills ->
                    _uiState.value = _uiState.value.copy(
                        skills = skills,
                        isLoading = false
                    )
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Unknown error",
                        isLoading = false
                    )
                }
            )
        }
    }
    
    fun toggleSkill(skillName: String, enabled: Boolean) {
        viewModelScope.launch {
            val currentSkills = _uiState.value.skills.toMutableList()
            val skillIndex = currentSkills.indexOfFirst { it.name == skillName }
            
            if (skillIndex != -1) {
                currentSkills[skillIndex] = currentSkills[skillIndex].copy(enabled = enabled)
                _uiState.value = _uiState.value.copy(skills = currentSkills)
            }
        }
    }
    
    fun refreshSkills() {
        loadSkills()
    }
}

data class SkillsUiState(
    val skills: List<Skill> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)