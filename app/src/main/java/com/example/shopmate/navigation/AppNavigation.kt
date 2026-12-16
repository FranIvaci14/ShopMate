
package com.example.shopmate.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.example.shopmate.screens.*

@Composable
fun AppNavigation() {

    var darkMode by remember {
        mutableStateOf(false)
    }

    val navController = rememberNavController()

    MaterialTheme(
        colorScheme = if (darkMode)
            darkColorScheme()
        else
            lightColorScheme()
    ) {
        Scaffold(
            bottomBar = {
                NavigationBar {

                    val currentRoute = navController
                        .currentBackStackEntryAsState()
                        .value?.destination?.route

                    NavigationBarItem(
                        selected = currentRoute == "home",
                        onClick = {
                            navController.navigate("home") {
                                popUpTo("home") {
                                    inclusive = false
                                }
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(Icons.Default.Home, null)
                        },
                        label = { Text("Početna") }
                    )

                    NavigationBarItem(
                        selected = currentRoute == "shopping",
                        onClick = {
                            navController.navigate("shopping") {
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(Icons.Default.ShoppingCart, null)
                        },
                        label = { Text("Kupovina") }
                    )

                    NavigationBarItem(
                        selected = currentRoute == "settings",
                        onClick = {
                            navController.navigate("settings") {
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(Icons.Default.Settings, null)
                        },
                        label = { Text("Postavke") }
                    )
                }
            }
        ) { padding ->

            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = Modifier.padding(padding)
            ) {

                composable("home") {
                    HomeScreen(navController)
                }

                composable("shopping") {
                    ShoppingScreen()
                }

                composable("settings") {
                    SettingsScreen(
                        darkMode = darkMode,
                        onThemeChange = { darkMode = it }
                    )
                }
            }
        }
    }
}
