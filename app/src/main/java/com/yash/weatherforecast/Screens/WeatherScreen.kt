package com.yash.weatherforecast.Screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yash.weatherforecast.Screens.Components.Header
import com.yash.weatherforecast.Screens.Components.TextBox
import com.yash.weatherforecast.viewmodel.WeatherViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yash.weatherforecast.Screens.Components.FiveDayCard
import com.yash.weatherforecast.Screens.Components.TwoFourHourForecast
import com.yash.weatherforecast.Screens.Components.WeatherCard

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen() {
    var city by remember { mutableStateOf("") }
    val appViewModel: WeatherViewModel = viewModel(factory = WeatherViewModel.Factory)
    val uiState by appViewModel.uiState.collectAsState()
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val scrollState = rememberScrollState()

    LaunchedEffect(Unit) {
        appViewModel.getCurrentForecast("faridabad")
        appViewModel.get24HourForecast("faridabad")
        appViewModel.getFiveDayForecast("faridabad")
    }

    Scaffold(
        topBar = { Header(scrollBehaviour = scrollBehavior) }
    ) { innerPadding ->
        LazyVerticalGrid(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // respects TopAppBar
                .padding(top = 16.dp), // pushes content below TopAppBar
            verticalArrangement = Arrangement.Top,
            columns = GridCells.Fixed(1)
        ) {
            item {
                // City input field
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
                        .padding(horizontal = 16.dp),
                    onSearchClick = {
                        appViewModel.getCurrentForecast(city)
                        appViewModel.get24HourForecast(city)
                        appViewModel.getFiveDayForecast(city)
                    }
                )
            }

            item {
                // Spacer to create some space between input and weather card
                Spacer(modifier = Modifier.padding(20.dp))
            }

            item {
                // Display current weather
                WeatherCard(
                    city = uiState.city,
                    iconCode = uiState.icon,
                    MinTemp = uiState.temp_min.toString(),
                    MaxTemp = uiState.temp_max.toString(),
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
                // Centering the Text
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center // This will center the text
                ) {
                    Text(
                        text = "5-day Forecast",
                        fontSize = 40.sp
                    )
                }
            }

            items(uiState.dailyForecast){
                forecast->
                FiveDayCard(forecast.date,forecast.minTemp.toString(),forecast.maxTemp.toString(),forecast.iconAtNoon )
            }
        }
    }
}

