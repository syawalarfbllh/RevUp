package com.example.revup.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Sell : Screen("sell")

    object Edit : Screen("edit/{motorId}") {
        fun createRoute(motorId: Int) = "edit/$motorId"
    }

    object Detail : Screen("detail_screen/{motorId}") {
        fun createRoute(motorId: Int) = "detail_screen/$motorId"
    }
}