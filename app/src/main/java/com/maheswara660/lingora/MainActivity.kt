package com.maheswara660.lingora

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.maheswara660.lingora.ui.screens.CustomWordsScreen
import com.maheswara660.lingora.ui.screens.DashboardScreen
import com.maheswara660.lingora.ui.screens.LessonScreen
import com.maheswara660.lingora.ui.screens.QuizScreen
import com.maheswara660.lingora.ui.screens.SettingsScreen
import com.maheswara660.lingora.ui.theme.CyberBackground
import com.maheswara660.lingora.ui.theme.DarkSlateCard
import com.maheswara660.lingora.ui.theme.ElectricPurple
import com.maheswara660.lingora.ui.theme.LingoraTheme
import com.maheswara660.lingora.ui.theme.NeonCyan
import com.maheswara660.lingora.ui.theme.TextMuted
import com.maheswara660.lingora.ui.theme.TextPrimary
import com.maheswara660.lingora.ui.viewmodel.LingoraViewModel

sealed class NavigationItem(val route: String, val title: String, val icon: ImageVector) {
    object Dashboard : NavigationItem("dashboard", "Dashboard", Icons.Default.Home)
    object Lessons : NavigationItem("lessons", "Lessons", Icons.Default.Book)
    object Quiz : NavigationItem("quiz", "Quiz", Icons.Default.AutoAwesome)
    object CustomWords : NavigationItem("custom", "Add Word", Icons.Default.Add)
    object Settings : NavigationItem("settings", "Settings", Icons.Default.Settings)
}

class MainActivity : ComponentActivity() {

    private val viewModel: LingoraViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LingoraTheme {
                val context = LocalContext.current

                // Listen to Toast events from ViewModel
                LaunchedEffect(Unit) {
                    viewModel.toastEvent.collect { message ->
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }

                LingoraAppMain(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun LingoraAppMain(viewModel: LingoraViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val navigationItems = listOf(
        NavigationItem.Dashboard,
        NavigationItem.Lessons,
        NavigationItem.Quiz,
        NavigationItem.CustomWords,
        NavigationItem.Settings
    )

    Scaffold(
        containerColor = CyberBackground,
        bottomBar = {
            NavigationBar(
                containerColor = DarkSlateCard,
                tonalElevation = 8.dp
            ) {
                navigationItems.forEach { item ->
                    val isSelected = currentRoute == item.route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            if (currentRoute != item.route) {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                tint = if (isSelected) NeonCyan else TextMuted
                            )
                        },
                        label = {
                            Text(
                                text = item.title,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) NeonCyan else TextMuted
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = ElectricPurple.copy(alpha = 0.2f)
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
            NavHost(
                navController = navController,
                startDestination = NavigationItem.Dashboard.route
            ) {
                composable(NavigationItem.Dashboard.route) {
                    DashboardScreen(
                        viewModel = viewModel,
                        onNavigateToLesson = { category ->
                            viewModel.setSelectedCategory(category)
                            navController.navigate(NavigationItem.Lessons.route)
                        },
                        onNavigateToQuiz = {
                            navController.navigate(NavigationItem.Quiz.route)
                        },
                        onNavigateToAddWord = {
                            navController.navigate(NavigationItem.CustomWords.route)
                        }
                    )
                }

                composable(NavigationItem.Lessons.route) {
                    LessonScreen(viewModel = viewModel)
                }

                composable(NavigationItem.Quiz.route) {
                    QuizScreen(viewModel = viewModel)
                }

                composable(NavigationItem.CustomWords.route) {
                    CustomWordsScreen(viewModel = viewModel)
                }

                composable(NavigationItem.Settings.route) {
                    SettingsScreen(viewModel = viewModel)
                }
            }
        }
    }
}