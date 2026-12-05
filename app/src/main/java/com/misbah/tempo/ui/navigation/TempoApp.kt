package com.misbah.tempo.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.misbah.tempo.ui.home.HomeScreen
import com.misbah.tempo.ui.settings.SettingsScreen
import com.misbah.tempo.ui.stats.StatsScreen
import com.misbah.tempo.ui.tasks.TasksScreen

enum class TempoDestination(val route: String, val label: String, val icon: ImageVector) {
    HOME("home", "Home", Icons.Filled.Home),
    TASKS("tasks", "Tasks", Icons.Filled.Checklist),
    STATS("stats", "Stats", Icons.Filled.BarChart),
    SETTINGS("settings", "Settings", Icons.Filled.Settings),
}

@Composable
fun TempoApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                TempoDestination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(TempoDestination.HOME.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TempoDestination.HOME.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(TempoDestination.HOME.route) {
                HomeScreen()
            }
            composable(TempoDestination.TASKS.route) {
                TasksScreen()
            }
            composable(TempoDestination.STATS.route) {
                StatsScreen()
            }
            composable(TempoDestination.SETTINGS.route) {
                SettingsScreen()
            }
        }
    }
}
