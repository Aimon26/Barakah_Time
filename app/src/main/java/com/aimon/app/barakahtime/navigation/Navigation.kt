package com.aimon.app.bluechat.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aimon.app.barakahtime.feature.home.presentation.HomeScreen
import com.aimon.app.barakahtime.feature.setup.presentation.SetupScreen



@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    startDestination: String
) {

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        composable(
            route = NavigationItem.setup.route
        ) {
            SetupScreen(navController)
        }
        composable(
            route = NavigationItem.home.route
        ) {
            HomeScreen(navController)
        }
    }
}