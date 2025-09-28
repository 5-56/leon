package com.leonai.mobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.leonai.mobile.ui.screen.chat.ChatScreen
import com.leonai.mobile.ui.screen.skills.SkillsScreen
import com.leonai.mobile.ui.screen.settings.SettingsScreen
import com.leonai.mobile.ui.screen.todo.TodoScreen

@Composable
fun LeonNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "chat"
    ) {
        composable("chat") {
            ChatScreen(navController = navController)
        }
        composable("skills") {
            SkillsScreen(navController = navController)
        }
        composable("todo") {
            TodoScreen(navController = navController)
        }
        composable("settings") {
            SettingsScreen(navController = navController)
        }
    }
}