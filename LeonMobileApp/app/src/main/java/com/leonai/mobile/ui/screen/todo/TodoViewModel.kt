package com.leonai.mobile.ui.screen.todo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leonai.mobile.data.model.TodoList
import com.leonai.mobile.data.repository.LeonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val repository: LeonRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()
    
    init {
        loadTodoLists()
    }
    
    private fun loadTodoLists() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            repository.getTodoLists().fold(
                onSuccess = { lists ->
                    _uiState.value = _uiState.value.copy(
                        todoLists = lists,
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
    
    fun createTodoList(name: String) {
        viewModelScope.launch {
            repository.createTodoList(name).fold(
                onSuccess = {
                    loadTodoLists() // Refresh the list
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Failed to create list"
                    )
                }
            )
        }
    }
    
    fun addTodoToList(listName: String, todoText: String) {
        viewModelScope.launch {
            repository.addTodoToList(listName, todoText).fold(
                onSuccess = {
                    loadTodoLists() // Refresh the list
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Failed to add todo"
                    )
                }
            )
        }
    }
    
    fun toggleTodoItem(listName: String, itemId: String) {
        // This would typically update the item's completion status
        // For now, we'll just refresh the lists
        loadTodoLists()
    }
    
    fun refreshTodoLists() {
        loadTodoLists()
    }
}

data class TodoUiState(
    val todoLists: List<TodoList> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)