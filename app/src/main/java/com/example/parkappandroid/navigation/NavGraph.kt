package com.example.parkappandroid.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.parkappandroid.ui.screens.ParkDetailScreen
import com.example.parkappandroid.ui.screens.ParkListScreen
import com.example.parkappandroid.ui.viewmodel.ParkViewModel

sealed class Screen(val route: String) {
    object ParkList : Screen("park_list")
    object ParkDetail : Screen("park_detail/{parkId}") {
        fun createRoute(parkId: Int) = "park_detail/$parkId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: ParkViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ParkList.route
    ) {
        composable(Screen.ParkList.route) {
            ParkListScreen(
                viewModel = viewModel,
                onParkClick = { parkId ->
                    navController.navigate(Screen.ParkDetail.createRoute(parkId))
                }
            )
        }

        composable(
            route = Screen.ParkDetail.route,
            arguments = listOf(navArgument("parkId") { type = NavType.IntType })
        ) { backStackEntry ->
            val parkId = backStackEntry.arguments?.getInt("parkId") ?: return@composable
            ParkDetailScreen(
                parkId = parkId,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

