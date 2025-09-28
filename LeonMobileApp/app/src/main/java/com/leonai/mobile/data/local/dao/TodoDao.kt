package com.leonai.mobile.data.local.dao

import androidx.room.*
import com.leonai.mobile.data.local.entity.TodoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {
    
    @Query("SELECT * FROM todos ORDER BY createdAt ASC")
    fun getAllTodos(): Flow<List<TodoEntity>>
    
    @Query("SELECT * FROM todos WHERE listName = :listName ORDER BY createdAt ASC")
    fun getTodosByList(listName: String): Flow<List<TodoEntity>>
    
    @Query("SELECT * FROM todos WHERE id = :id")
    suspend fun getTodoById(id: String): TodoEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodo(todo: TodoEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodos(todos: List<TodoEntity>)
    
    @Update
    suspend fun updateTodo(todo: TodoEntity)
    
    @Delete
    suspend fun deleteTodo(todo: TodoEntity)
    
    @Query("DELETE FROM todos WHERE id = :id")
    suspend fun deleteTodoById(id: String)
    
    @Query("DELETE FROM todos WHERE listName = :listName")
    suspend fun deleteTodosByList(listName: String)
    
    @Query("DELETE FROM todos")
    suspend fun clearAllTodos()
    
    @Query("SELECT * FROM todos WHERE completed = :completed ORDER BY createdAt ASC")
    fun getTodosByCompletion(completed: Boolean): Flow<List<TodoEntity>>
}