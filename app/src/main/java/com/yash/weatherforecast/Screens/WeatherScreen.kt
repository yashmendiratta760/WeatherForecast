package com.yash.weatherforecast.Screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yash.weatherforecast.Screens.Components.*
import com.yash.weatherforecast.viewmodel.WeatherViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen() {
    var city by remember { mutableStateOf("") }
    val appViewModel: WeatherViewModel = viewModel(factory = WeatherViewModel.Factory)
    val uiState by appViewModel.uiState.collectAsState()
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    LaunchedEffect(Unit) {
        if (uiState.city.isBlank()) {
            appViewModel.getCurrentForecast("faridabad")
            appViewModel.get24HourForecast("faridabad")
            appViewModel.getFiveDayForecast("faridabad")
        }
    }

    Scaffold(modifier = Modifier.background(MaterialTheme.colorScheme.background),
        topBar = { Header(scrollBehaviour = scrollBehavior) }
    ) { innerPadding ->
        LazyVerticalGrid(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(top = 16.dp),
            verticalArrangement = Arrangement.Top,
            columns = GridCells.Fixed(1)
        ) {
            item {
                TextBox(
                    value = city,
                    onValueChange = { city = it },
                    label = "Enter City Name",
                    keyboardOption = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Done
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                        .clip(RoundedCornerShape(50.dp)),
                    onSearchClick = {
                        appViewModel.getCurrentForecast(city)
                        appViewModel.get24HourForecast(city)
                        appViewModel.getFiveDayForecast(city)
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
            }

            val firstDay = uiState.dailyForecast.firstOrNull()
            item {
                WeatherCard(
                    city = uiState.city,
                    iconCode = uiState.icon,
                    MinTemp = firstDay?.minTemp?.toString() ?: "--",
                    MaxTemp = firstDay?.maxTemp?.toString() ?: "--",
                    Feelslike = uiState.feels_like.toString(),
                    WindSpeed = uiState.wind_speed.toString(),
                    Rain = uiState.rain.toString(),
                    Sunrise = uiState.sunrise,
                    Sunset = uiState.sunset,
                    temp = uiState.temp.toString(),
                    forecasts = uiState.forecasts
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "5-day Forecast",
                        style = MaterialTheme.typography.headlineMedium // More adaptive than fixed sp
                    )
                }
            }

            items(uiState.dailyForecast) { forecast ->
                FiveDayCard(
                    date = forecast.date,
                    mintemp = forecast.minTemp.toString(),
                    maxtemp = forecast.maxTemp.toString(),
                    iconCode = forecast.iconAtNoon
                )
            }
        }
    }
}
