package com.example.revup.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.revup.ui.*

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: MotorViewModel = viewModel(factory = MotorViewModel.Factory)
) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        // --- AUTH MODULE ---
        composable("splash") { SplashScreen(navController) }
        composable("onboarding") { OnboardingScreen(navController) }
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }

        // --- MAIN MODULE ---
        composable("home") { HomeScreen(navController, viewModel) }
        composable("favorite") { FavoriteScreen(navController, viewModel) }
        composable("sell") { SellScreen(navController, viewModel) }
        composable("activity") { ActivityScreen(navController) }
        composable("profile") { ProfileScreen(navController) }

        // --- PROFILE SUB-MENU ---
        composable("edit_profile") { EditProfileScreen(navController) }
        composable("change_password") { ChangePasswordScreen(navController) }

        // --- DETAIL & ADD/EDIT ---
        composable(
            route = "detail_screen/{motorId}",
            arguments = listOf(navArgument("motorId") { type = NavType.IntType })
        ) { backStackEntry ->
            val motorId = backStackEntry.arguments?.getInt("motorId") ?: 0
            DetailScreen(navController, viewModel, motorId)
        }

        composable(
            route = "add_edit_motor?motorId={motorId}",
            arguments = listOf(navArgument("motorId") { nullable = true; type = NavType.StringType })
        ) { backStackEntry ->
            val motorId = backStackEntry.arguments?.getString("motorId")?.toIntOrNull()
            AddEditMotorScreen(navController, viewModel, motorId)
        }
    }
}