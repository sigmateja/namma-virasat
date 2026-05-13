package com.example.finalprojectmindmatrix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.finalprojectmindmatrix.ui.*
import com.example.finalprojectmindmatrix.ui.theme.FinalProjectMindmatrixTheme

class MainActivity : ComponentActivity() {
    private val viewModel: VirasatViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FinalProjectMindmatrixTheme {
                VirasatApp(viewModel)
            }
        }
    }
}

sealed class Screen(val route: String, val titleEn: String, val titleKn: String, val icon: ImageVector) {
    object Home : Screen("home", "Discover", "ಅನ್ವೇಷಿಸಿ", Icons.Filled.Home)
    object Scanner : Screen("scanner", "Scanner", "ಸ್ಕ್ಯಾನರ್", Icons.Filled.QrCodeScanner)
    object Passport : Screen("passport", "Passport", "ಪಾಸ್‌ಪೋರ್ಟ್", Icons.Filled.Map)
    object About : Screen("about", "About", "ಬಗ್ಗೆ", Icons.Filled.Info)
}

@Composable
fun VirasatApp(viewModel: VirasatViewModel) {
    val navController = rememberNavController()
    val isKannada by viewModel.isKannada.collectAsState()

    val navItems = listOf(Screen.Home, Screen.Scanner, Screen.Passport, Screen.About)

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            // Hide bottom bar on detail screen
            if (currentRoute != "detail/{siteId}") {
                NavigationBar {
                    navItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = null) },
                            label = { Text(if (isKannada) screen.titleKn else screen.titleEn) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // padding applies where bottom bar is present
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onNavigateToDetail = { siteId ->
                        navController.navigate("detail/$siteId")
                    }
                )
            }
            composable("detail/{siteId}") { backStackEntry ->
                val siteId = backStackEntry.arguments?.getString("siteId") ?: return@composable
                DetailScreen(
                    siteId = siteId,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigateToScanner = {
                        // Navigate to scanner, maybe set a state if needed
                        navController.navigate(Screen.Scanner.route)
                    }
                )
            }
            composable(Screen.Scanner.route) {
                ScannerScreen(
                    viewModel = viewModel,
                    onNavigateToDetail = { siteId ->
                        navController.navigate("detail/$siteId") {
                            popUpTo(Screen.Scanner.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Passport.route) {
                PassportScreen(viewModel = viewModel)
            }
            composable(Screen.About.route) {
                AboutScreen(viewModel = viewModel)
            }
        }
    }
}