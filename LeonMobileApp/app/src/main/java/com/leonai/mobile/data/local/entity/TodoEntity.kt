package com.leonai.mobile.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.leonai.mobile.data.model.TodoItem

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey
    val id: String,
    val text: String,
    val completed: Boolean,
    val listName: String,
    val createdAt: Long
) {
    fun toTodoItem(): TodoItem {
        return TodoItem(
            id = id,
            text = text,
            completed = completed,
            listName = listName,
            createdAt = createdAt
        )
    }
    
    companion object {
        fun fromTodoItem(item: TodoItem): TodoEntity {
            return TodoEntity(
                id = item.id,
                text = item.text,
                completed = item.completed,
                listName = item.listName,
                createdAt = item.createdAt
            )
        }
    }
}