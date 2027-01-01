package com.example.a0267_nyetorbanksampah.ui.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object Profile : Screen("profile")

    // Nasabah
    data object HomeNasabah : Screen("home_nasabah")
    data object Deposit : Screen("deposit")
    data object Reward : Screen("reward")

    // Admin
    data object HomeAdmin : Screen("home_admin")
    data object ManageCategoryReward : Screen("manage_category_reward")
    data object VerifyTransaction : Screen("verify_transaction")
}