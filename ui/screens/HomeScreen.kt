package com.tecsup.weatherexplorer.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.tecsup.weatherexplorer.navigation.Screen
import com.tecsup.weatherexplorer.viewmodel.CityState
import com.tecsup.weatherexplorer.viewmodel.WeatherState
import com.tecsup.weatherexplorer.viewmodel.WeatherViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: WeatherViewModel = viewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    val cityState by viewModel.cityState.collectAsState()
    val weatherState by viewModel.weatherState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Explorador de Clima") }

            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Buscador
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                    viewModel.searchCities(it)
                },
                label = { Text("Buscar ciudad...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Lista de sugerencias
            when (val state = cityState) {
                is CityState.Loading -> CircularProgressIndicator()
                is CityState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
                is CityState.Success -> {
                    LazyColumn(modifier = Modifier.fillMaxWidth().heightIn(max = 200.dp)) {
                        items(state.cities) { city ->
                            ListItem(
                                headlineContent = { Text("${city.name}, ${city.country}") },
                                modifier = Modifier.clickable {
                                    // Al hacer clic, se carga el clima y se limpia la búsqueda
                                    viewModel.getWeatherForCity(city.lat, city.lon, city.name)
                                    searchQuery = ""
                                    viewModel.searchCities("")
                                }
                            )
                        }
                    }
                }
                else -> {}
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjeta del clima (Aquí es donde ocurre la navegación real)
            when (val state = weatherState) {
                is WeatherState.Loading -> CircularProgressIndicator()
                is WeatherState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
                is WeatherState.Success -> {
                    val weather = state.weather
                    // En la parte del Card de weatherState.Success
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable {
                            navController.navigate(
                                Screen.Detail.createRoute(
                                    lat = weather.coord.lat,
                                    lon = weather.coord.lon,
                                    cityName = weather.name,
                                    country = weather.sys.country ?: ""
                                )
                            )
                        }
                    )
                    {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = weather.name, style = MaterialTheme.typography.titleLarge)
                            Text(text = "${weather.main.temp} °C", style = MaterialTheme.typography.displayMedium)
                            Text(text = "Toca para ver detalles completos", color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                else -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Busca una ciudad para comenzar")
                    }
                }
            }
        }
    }
}