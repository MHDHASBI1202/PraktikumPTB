package com.example.shopinglist.navigation

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("shopping_list", "Shopping List")
    object Profile : Screen("profile", "Profile")
    object Settings : Screen("settings", "Settings")
}