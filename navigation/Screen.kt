package com.tecsup.weatherexplorer.navigation

sealed class Screen(val route: String) {

    data object Home : Screen("home")

    /**
     * Pantalla de detalle
     */
    data object Detail : Screen("detail/{lat}/{lon}/{cityName}/{country}") {

        fun createRoute(
            lat: Double,
            lon: Double,
            cityName: String,
            country: String
        ): String {

            return "detail/$lat/$lon/$cityName/$country"
        }
    }

    /**
     * Pantalla de historial (Forecast)
     */
    data object History : Screen("history/{lat}/{lon}/{cityName}") {

        fun createRoute(
            lat: Double,
            lon: Double,
            cityName: String
        ): String {

            return "history/$lat/$lon/$cityName"
        }
    }
}