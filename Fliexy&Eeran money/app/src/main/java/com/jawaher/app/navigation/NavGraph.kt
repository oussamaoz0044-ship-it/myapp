package com.jawaher.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jawaher.app.data.PointsRepository
import com.jawaher.app.data.UserRepository
import com.jawaher.app.ui.screens.MainScreen
import com.jawaher.app.ui.screens.RedemptionsScreen
import com.jawaher.app.ui.screens.RewardsScreen
import com.jawaher.app.viewmodel.MainViewModel
import com.jawaher.app.viewmodel.MainViewModelFactory

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val mainViewModel: MainViewModel = viewModel(factory = MainViewModelFactory(UserRepository(navController.context), PointsRepository()))
    val userId by mainViewModel.userId.collectAsState()

    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            MainScreen(navController = navController, viewModel = mainViewModel)
        }
        composable("rewards") {
            RewardsScreen()
        }
        composable("redemptions") {
            userId?.let { RedemptionsScreen(userId = it) }
        }
    }
}