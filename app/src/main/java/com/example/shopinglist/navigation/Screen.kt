package com.example.shopinglist.navigation

sealed class Screen(val route: String, val title: String) {
    // Halaman utama (Home), letak menunya di Bottom Navigation Bar
    object Home : Screen("shopping_list", "Shopping List")

    // Halaman Profile, letak menunya di Bottom Navigation Bar
    object Profile : Screen("profile", "Profile")

    // Halaman Setting, letak menunya di Drawer
    object Settings : Screen("settings", "Settings")
}