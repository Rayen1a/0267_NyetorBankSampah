package com.example.a0267_nyetorbanksampah.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a0267_nyetorbanksampah.ui.screens.ProfileScreen
import com.example.a0267_nyetorbanksampah.ui.screens.admin.HomeAdminScreen
import com.example.a0267_nyetorbanksampah.ui.screens.admin.ManageCategoryRewardScreen
import com.example.a0267_nyetorbanksampah.ui.screens.admin.VerifyTransactionScreen
import com.example.a0267_nyetorbanksampah.ui.screens.auth.LoginScreen
import com.example.a0267_nyetorbanksampah.ui.screens.auth.RegisterScreen
import com.example.a0267_nyetorbanksampah.ui.screens.nasabah.DepositScreen
import com.example.a0267_nyetorbanksampah.ui.screens.nasabah.HomeNasabahScreen
import com.example.a0267_nyetorbanksampah.ui.screens.nasabah.RewardScreen
import com.example.a0267_nyetorbanksampah.ui.viewmodel.AuthViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.CategoryRewardViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.DepositViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.RedemptionViewModel

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel,
    categoryRewardViewModel: CategoryRewardViewModel,
    depositViewModel: DepositViewModel,
    redemptionViewModel: RedemptionViewModel
) {
    val navController = rememberNavController()

    val startDestination = if (authViewModel.isLoggedIn()) {
        if (authViewModel.getUserRole().equals("admin", ignoreCase = true)) {
            Screen.HomeAdmin.route
        } else {
            Screen.HomeNasabah.route
        }
    } else {
        Screen.Login.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                authViewModel = authViewModel,
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onLoginSuccess = { role ->
                    val target = if (role.equals("admin", ignoreCase = true)) {
                        Screen.HomeAdmin.route
                    } else {
                        Screen.HomeNasabah.route
                    }
                    navController.navigate(target) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                authViewModel = authViewModel,
                onNavigateBackToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                authViewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        // ========================
        // NASABAH
        // ========================
        composable(Screen.HomeNasabah.route) {
            HomeNasabahScreen(
                authViewModel = authViewModel,
                categoryRewardViewModel = categoryRewardViewModel,
                depositViewModel = depositViewModel,
                redemptionViewModel = redemptionViewModel,
                onNavigateToDeposit = { navController.navigate(Screen.Deposit.route) },
                onNavigateToReward = { navController.navigate(Screen.Reward.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }

        composable(Screen.Deposit.route) {
            DepositScreen(
                categoryRewardViewModel = categoryRewardViewModel,
                depositViewModel = depositViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Reward.route) {
            RewardScreen(
                categoryRewardViewModel = categoryRewardViewModel,
                redemptionViewModel = redemptionViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // ========================
        // ADMIN
        // ========================
        composable(Screen.HomeAdmin.route) {
            HomeAdminScreen(
                authViewModel = authViewModel,
                categoryRewardViewModel = categoryRewardViewModel,
                depositViewModel = depositViewModel,
                redemptionViewModel = redemptionViewModel,
                onNavigateToManage = { navController.navigate(Screen.ManageCategoryReward.route) },
                onNavigateToVerify = { navController.navigate(Screen.VerifyTransaction.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }

        composable(Screen.ManageCategoryReward.route) {
            ManageCategoryRewardScreen(
                categoryRewardViewModel = categoryRewardViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.VerifyTransaction.route) {
            VerifyTransactionScreen(
                depositViewModel = depositViewModel,
                redemptionViewModel = redemptionViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}