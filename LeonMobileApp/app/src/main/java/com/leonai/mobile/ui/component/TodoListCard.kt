package com.leonai.mobile.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.leonai.mobile.data.model.TodoItem
import com.leonai.mobile.data.model.TodoList

@Composable
fun TodoListCard(
    todoList: TodoList,
    onAddItem: (String, String) -> Unit,
    onToggleItem: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // List Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = todoList.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                
                Row {
                    IconButton(onClick = { showAddDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = "Add Item")
                    }
                    IconButton(onClick = { expanded = !expanded }) {
                        Icon(
                            if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = if (expanded) "Collapse" else "Expand"
                        )
                    }
                }
            }
            
            // Items Count
            Text(
                text = "${todoList.items.size} items",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            // Items List
            if (expanded && todoList.items.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(todoList.items) { item ->
                        TodoItemRow(
                            item = item,
                            onToggle = { onToggleItem(todoList.name, item.id) }
                        )
                    }
                }
            }
        }
    }
    
    // Add Item Dialog
    if (showAddDialog) {
        AddTodoItemDialog(
            listName = todoList.name,
            onDismiss = { showAddDialog = false },
            onAdd = { itemText ->
                onAddItem(todoList.name, itemText)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun TodoItemRow(
    item: TodoItem,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = item.completed,
            onCheckedChange = { onToggle() }
        )
        
        Spacer(modifier = Modifier.width(8.dp))
        
        Text(
            text = item.text,
            style = MaterialTheme.typography.bodyMedium,
            color = if (item.completed) 
                MaterialTheme.colorScheme.onSurfaceVariant 
            else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun AddTodoItemDialog(
    listName: String,
    onDismiss: () -> Unit,
    onAdd: (String) -> Unit
) {
    var itemText by remember { mutableStateOf("") }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Item to $listName") },
        text = {
            OutlinedTextField(
                value = itemText,
                onValueChange = { itemText = it },
                label = { Text("Item Text") },
                placeholder = { Text("Enter item description") }
            )
        },
        confirmButton = {
            TextButton(
                onClick = { onAdd(itemText) },
                enabled = itemText.isNotBlank()
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}