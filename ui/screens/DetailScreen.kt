package com.tecsup.weatherexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.tecsup.weatherexplorer.navigation.Screen
import com.tecsup.weatherexplorer.ui.components.ErrorView
import com.tecsup.weatherexplorer.ui.components.LoadingView
import com.tecsup.weatherexplorer.ui.components.WeatherCard
import com.tecsup.weatherexplorer.viewmodel.WeatherState
import com.tecsup.weatherexplorer.viewmodel.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavHostController,
    lat: Double,
    lon: Double,
    cityName: String,
    country: String,
    viewModel: WeatherViewModel = viewModel()
) {

    val state by viewModel.weatherState.collectAsState()

    LaunchedEffect(lat, lon) {
        viewModel.getWeatherForCity(
            lat = lat,
            lon = lon,
            cityName = cityName
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("$cityName, $country")
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            navController.navigate(
                                Screen.History.createRoute(
                                    lat = lat,
                                    lon = lon,
                                    cityName = cityName
                                )
                            )
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = "Historial"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when (val currentState = state) {

                is WeatherState.Loading -> {
                    LoadingView()
                }

                is WeatherState.Error -> {
                    ErrorView(
                        message = currentState.message
                    )
                }

                is WeatherState.Success -> {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {

                        currentState.imageUrl?.let { url ->

                            AsyncImage(
                                model = url,
                                contentDescription = "Imagen de $cityName",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(240.dp),
                                contentScale = ContentScale.Crop
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        WeatherCard(
                            weather = currentState.weather,
                            onDetailClick = {
                                navController.navigate(
                                    Screen.History.createRoute(
                                        lat = lat,
                                        lon = lon,
                                        cityName = cityName
                                    )
                                )
                            }
                        )
                    }
                }

                else -> {}
            }
        }
    }
}