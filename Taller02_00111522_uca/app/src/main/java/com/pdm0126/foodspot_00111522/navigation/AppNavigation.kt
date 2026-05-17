package com.pdm0126.foodspot_00111522.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pdm0126.foodspot_00111522.screens.detail.DetailScreen
import com.pdm0126.foodspot_00111522.screens.detail.DetailViewModel
import com.pdm0126.foodspot_00111522.screens.home.HomeScreen
import com.pdm0126.foodspot_00111522.screens.home.HomeViewModel
import com.pdm0126.foodspot_00111522.screens.search.SearchScreen
import com.pdm0126.foodspot_00111522.screens.search.SearchViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            val homeViewModel: HomeViewModel = viewModel()
            HomeScreen(
                viewModel = homeViewModel,
                onNavigateToSearch = { navController.navigate("search") },
                onNavigateToDetail = { restaurantId ->
                    navController.navigate("detail/$restaurantId")
                }
            )
        }

        composable("search") {
            val searchViewModel: SearchViewModel = viewModel()
            SearchScreen(
                viewModel = searchViewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDetail = { restaurantId ->
                    navController.navigate("detail/$restaurantId")
                }
            )
        }

        composable(
            route = "detail/{restaurantId}",
            arguments = listOf(navArgument("restaurantId") { type = NavType.IntType })
        ) { backStackEntry ->
            val restaurantId = backStackEntry.arguments?.getInt("restaurantId") ?: 0
            val detailViewModel: DetailViewModel = viewModel()

            DetailScreen(
                viewModel = detailViewModel,
                restaurantId = restaurantId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}