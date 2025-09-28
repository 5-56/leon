package com.leonai.mobile.ui.screen.settings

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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Top App Bar
        TopAppBar(
            title = { 
                Text(
                    "Settings",
                    fontWeight = FontWeight.Bold
                ) 
            },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )
        
        // Settings Content
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Server Settings
            item {
                SettingsSection(title = "Server Configuration") {
                    SettingsItem(
                        icon = Icons.Default.Cloud,
                        title = "Server URL",
                        subtitle = uiState.serverUrl,
                        onClick = { /* Open server URL dialog */ }
                    )
                    SettingsItem(
                        icon = Icons.Default.Wifi,
                        title = "Connection Status",
                        subtitle = if (uiState.isConnected) "Connected" else "Disconnected",
                        onClick = { /* Test connection */ }
                    )
                }
            }
            
            // Voice Settings
            item {
                SettingsSection(title = "Voice Settings") {
                    SettingsItem(
                        icon = Icons.Default.Mic,
                        title = "Voice Recognition",
                        subtitle = if (uiState.voiceEnabled) "Enabled" else "Disabled",
                        onClick = { viewModel.toggleVoice() }
                    )
                    SettingsItem(
                        icon = Icons.Default.VolumeUp,
                        title = "Text-to-Speech",
                        subtitle = if (uiState.ttsEnabled) "Enabled" else "Disabled",
                        onClick = { viewModel.toggleTTS() }
                    )
                }
            }
            
            // Privacy Settings
            item {
                SettingsSection(title = "Privacy") {
                    SettingsItem(
                        icon = Icons.Default.Security,
                        title = "Offline Mode",
                        subtitle = if (uiState.offlineMode) "Enabled" else "Disabled",
                        onClick = { viewModel.toggleOfflineMode() }
                    )
                    SettingsItem(
                        icon = Icons.Default.Delete,
                        title = "Clear Chat History",
                        subtitle = "Remove all conversation data",
                        onClick = { viewModel.clearChatHistory() }
                    )
                }
            }
            
            // About
            item {
                SettingsSection(title = "About") {
                    SettingsItem(
                        icon = Icons.Default.Info,
                        title = "Version",
                        subtitle = uiState.appVersion,
                        onClick = { }
                    )
                    SettingsItem(
                        icon = Icons.Default.Help,
                        title = "Help & Support",
                        subtitle = "Get help with Leon",
                        onClick = { /* Open help */ }
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        content()
    }
}

@Composable
fun SettingsItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                modifier = Modifier.size(20.dp)
            )
        }
    }
}