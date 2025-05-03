package com.yash.weatherforecast.Screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.yash.weatherforecast.Screens.Components.Header
import com.yash.weatherforecast.Screens.Components.TextBox
import com.yash.weatherforecast.viewmodel.WeatherViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yash.weatherforecast.Screens.Components.TwoFourHourForecast
import com.yash.weatherforecast.Screens.Components.WeatherCard

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen() {
    val scrollState = rememberScrollState()
    var city by remember { mutableStateOf("") }
    val appViewModel:WeatherViewModel = viewModel(factory = WeatherViewModel.Factory)
    val uiState by appViewModel.uiState.collectAsState()
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    LaunchedEffect(Unit) {
        appViewModel.getCurrentForecast("faridabad")
        appViewModel.get24HourForecast("faridabad")
    }
    Scaffold(
        topBar = { Header(scrollBehaviour = scrollBehavior) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(innerPadding) // respects TopAppBar
                .padding(top = 16.dp), // pushes content below TopAppBar
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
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
                }
            )


            Spacer(modifier = Modifier.padding(20.dp))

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
    }
}
