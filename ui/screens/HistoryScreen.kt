package com.tecsup.weatherexplorer.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.tecsup.weatherexplorer.data.model.WeatherDataPoint
import com.tecsup.weatherexplorer.ui.components.DateRangePicker
import com.tecsup.weatherexplorer.ui.components.WeatherHistoryChart
import com.tecsup.weatherexplorer.viewmodel.ForecastState
import com.tecsup.weatherexplorer.viewmodel.WeatherViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    navController: NavHostController,
    lat: Double,
    lon: Double,
    cityName: String,
    viewModel: WeatherViewModel = viewModel()
) {

    val forecastState by viewModel.forecastState.collectAsState()

    var startDate by remember {
        mutableStateOf<Long?>(null)
    }

    var endDate by remember {
        mutableStateOf<Long?>(null)
    }

    LaunchedEffect(Unit) {
        viewModel.getForecast(lat, lon)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Pronóstico de $cityName")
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
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Text(
                "Seleccione el rango de fechas",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            DateRangePicker(
                label = "Fecha inicio",
                selectedDate = startDate,
                onDateSelected = {
                    startDate = it
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            DateRangePicker(
                label = "Fecha fin",
                selectedDate = endDate,
                onDateSelected = {
                    endDate = it
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            when (val state = forecastState) {

                is ForecastState.Loading -> {

                    CircularProgressIndicator()
                }

                is ForecastState.Error -> {

                    Text(state.message)
                }

                is ForecastState.Success -> {

                    val forecastList = state.forecast.list

                    val filteredForecast = forecastList.filter {

                        val millis =
                            it.dt * 1000L

                        val afterStart =
                            startDate == null || millis >= startDate!!

                        val beforeEnd =
                            endDate == null || millis <= endDate!!

                        afterStart && beforeEnd
                    }

                    val temperatureData =
                        filteredForecast.map {

                            WeatherDataPoint(
                                date = Instant.ofEpochSecond(it.dt)
                                    .atZone(ZoneId.systemDefault())
                                    .toLocalDate(),
                                value = it.main.temp.toFloat()
                            )
                        }

                    val humidityData =
                        filteredForecast.map {

                            WeatherDataPoint(
                                date = Instant.ofEpochSecond(it.dt)
                                    .atZone(ZoneId.systemDefault())
                                    .toLocalDate(),
                                value = it.main.humidity.toFloat()
                            )
                        }

                    Text(
                        "Temperatura (°C)",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    WeatherHistoryChart(
                        dataPoints = temperatureData
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        "Humedad (%)",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    WeatherHistoryChart(
                        dataPoints = humidityData
                    )
                }

                else -> {}
            }
        }
    }
}