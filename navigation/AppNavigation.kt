package com.tecsup.weatherexplorer.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tecsup.weatherexplorer.ui.screens.DetailScreen
import com.tecsup.weatherexplorer.ui.screens.HistoryScreen
import com.tecsup.weatherexplorer.ui.screens.HomeScreen

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {

        composable(Screen.Home.route) {

            HomeScreen(
                navController = navController
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("lat") { type = NavType.StringType },
                navArgument("lon") { type = NavType.StringType },
                navArgument("cityName") { type = NavType.StringType },
                navArgument("country") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val lat = backStackEntry.arguments
                ?.getString("lat")
                ?.toDoubleOrNull() ?: 0.0

            val lon = backStackEntry.arguments
                ?.getString("lon")
                ?.toDoubleOrNull() ?: 0.0

            val cityName = backStackEntry.arguments
                ?.getString("cityName")
                ?.let(Uri::decode)
                ?: ""

            val country = backStackEntry.arguments
                ?.getString("country")
                ?.let(Uri::decode)
                ?: ""

            DetailScreen(
                navController = navController,
                lat = lat,
                lon = lon,
                cityName = cityName,
                country = country
            )
        }

        composable(
            route = Screen.History.route,
            arguments = listOf(
                navArgument("lat") { type = NavType.StringType },
                navArgument("lon") { type = NavType.StringType },
                navArgument("cityName") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val lat = backStackEntry.arguments
                ?.getString("lat")
                ?.toDoubleOrNull() ?: 0.0

            val lon = backStackEntry.arguments
                ?.getString("lon")
                ?.toDoubleOrNull() ?: 0.0

            val cityName = backStackEntry.arguments
                ?.getString("cityName")
                ?.let(Uri::decode)
                ?: ""

            HistoryScreen(
                navController = navController,
                lat = lat,
                lon = lon,
                cityName = cityName
            )
        }
    }
}