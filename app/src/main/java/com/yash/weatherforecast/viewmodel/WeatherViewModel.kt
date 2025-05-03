package com.yash.weatherforecast.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import com.yash.weatherforecast.MainApplication
import com.yash.weatherforecast.Repository.NetworkWeatherRepository
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
class WeatherViewModel(private val repository: NetworkWeatherRepository) : ViewModel()
{



    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()



    @RequiresApi(Build.VERSION_CODES.O)
    fun getForecast(city: String)
    {
        viewModelScope.launch {
            val forecast = repository.getForecast(city)
            val temp = forecast.main.temp
            val temp_min = forecast.main.temp_min
            val temp_max = forecast.main.temp_max
            val feels_like = forecast.main.feels_like
            val icon = forecast.weather.first().icon
            val wind_speed = forecast.wind.speed
            val rain = forecast.rain?.`1h` ?: 0.0
            val sunrise = formatUnixTime(forecast.sys.sunrise)
            val sunset = formatUnixTime(forecast.sys.sunset)
            _uiState.update { currentState ->
                currentState.copy(city = city.split(" ").joinToString(" ") { it.capitalize() },
                    temp = temp,
                    temp_min = temp_min,
                    temp_max = temp_max,
                    feels_like = feels_like,
                    icon = icon,
                    wind_speed = wind_speed,
                    rain = rain,
                    sunrise = sunrise,
                    sunset = sunset)
            }
        }


    }



    @RequiresApi(Build.VERSION_CODES.O)
    private fun formatUnixTime(timestamp: Long): String {
        val formatter = DateTimeFormatter.ofPattern("hh:mm a")
            .withZone(ZoneId.systemDefault())
        return formatter.format(Instant.ofEpochSecond(timestamp))
    }



    companion object
    {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application =(this[APPLICATION_KEY] as MainApplication)
                val weatherRepository = application.container.weatherRepository
                WeatherViewModel(weatherRepository)
            }
        }
    }
}