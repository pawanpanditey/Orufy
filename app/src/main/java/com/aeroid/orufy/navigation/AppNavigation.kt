package com.aeroid.orufy.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.aeroid.orufy.presentation.AppViewModel
import com.aeroid.orufy.presentation.HistoryScreen
import com.aeroid.orufy.presentation.HomeScreen
import com.aeroid.orufy.presentation.WebviewScreen

@Composable
fun AppNavigation(appViewModel: AppViewModel) {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HomeScreen){

        composable<Routes.HomeScreen> {
            HomeScreen(
                navController = navController,
                appViewModel = appViewModel
            )
        }

        composable<Routes.WebviewScreen> { backStackEntry ->

            val args = backStackEntry.toRoute<Routes.WebviewScreen>()
            WebviewScreen(
                navController = navController,
                currentUrl = args.url
            )
        }

        composable<Routes.HistoryScreen> {
            HistoryScreen(
                navController = navController,
                appViewModel = appViewModel
            )
        }
    }
}