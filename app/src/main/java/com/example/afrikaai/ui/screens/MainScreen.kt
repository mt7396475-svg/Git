package com.example.afrikaai.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Ask : Screen("ask", "Ask", Icons.Default.Message)
    object Translate : Screen("translate", "Translate", Icons.Default.Language)
    object Explore : Screen("explore", "Explore", Icons.Default.Explore)
    object Vision : Screen("vision", "Vision", Icons.Default.Visibility)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var currentTab by remember { mutableStateOf<Screen>(Screen.Ask) }
    var chatMessages by remember { mutableStateOf<List<ChatMessage>>(emptyList()) }
    var chatFocus by remember { mutableStateOf("General") }

    val items = listOf(
        Screen.Ask,
        Screen.Translate,
        Screen.Explore,
        Screen.Vision
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AFRIKA AI", style = MaterialTheme.typography.titleLarge) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentTab == screen,
                        onClick = { currentTab = screen },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                Screen.Ask -> AskScreen(
                    messages = chatMessages,
                    onMessagesChanged = { chatMessages = it },
                    currentFocus = chatFocus,
                    onFocusChanged = { chatFocus = it }
                )
                Screen.Translate -> TranslateScreen()
                Screen.Explore -> ExploreScreen(
                    onAskAboutTopic = { prompt ->
                        chatFocus = "Cities & Travel"
                        chatMessages = chatMessages + ChatMessage(
                            id = "u-${System.currentTimeMillis()}",
                            role = "user",
                            text = prompt,
                            focus = "Cities & Travel"
                        )
                        currentTab = Screen.Ask
                    }
                )
                Screen.Vision -> VisionScreen()
            }
        }
    }
}
