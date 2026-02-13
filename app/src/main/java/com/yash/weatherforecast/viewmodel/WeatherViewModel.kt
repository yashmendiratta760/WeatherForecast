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
    fun getCurrentForecast(city: String)
    {
        viewModelScope.launch {
            val coordinates = repository.getCoordinates(city)
            val forecast = repository.getForecast(coordinates.first().lat,coordinates.first().lon)
            val currentForecast = forecast.list.first()
            val temp = currentForecast.main.temp
            val temp_min = currentForecast.main.temp_min
            val temp_max = currentForecast.main.temp_max
            val feels_like = currentForecast.main.feels_like
            val icon = currentForecast.weather.first().icon
            val wind_speed = currentForecast.wind.speed
            val rain = currentForecast.rain?.h3 ?: 0.0
            val sunrise = formatUnixTime(forecast.city.sunrise)
            val sunset = formatUnixTime(forecast.city.sunset)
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
    fun get24HourForecast(city: String) {
        viewModelScope.launch {
            val coordinates = repository.getCoordinates(city)
            val lat = coordinates.firstOrNull()?.lat
            val lon = coordinates.firstOrNull()?.lon

            if (lat != null && lon != null) {
                val forecast = repository.getForecast(lat, lon)


                val currentTime = System.currentTimeMillis() / 1000
                val twentyFourHoursLater = currentTime + 24 * 60 * 60

                val forecastsForNext24Hours = forecast.list.filter { forecastItem ->
                    forecastItem.dt in currentTime..twentyFourHoursLater
                }


                val forecastDataList = forecastsForNext24Hours.map { forecastItem ->
                    ForeCastData(
                        time = formatUnixTime(forecastItem.dt),
                        icon = forecastItem.weather.first().icon,
                        temp = forecastItem.main.temp
                    )
                }

                // Update UI state (if necessary)
                _uiState.update { currentState ->
                    currentState.copy(
                        city = city.split(" ").joinToString(" ") { it.capitalize() },
                        forecasts = forecastDataList
                    )
                }
            }
        }
    }

    fun getFiveDayForecast(city: String) {
        viewModelScope.launch {
            val coordinates = repository.getCoordinates(city)
            val lat = coordinates.first().lat
            val lon = coordinates.first().lon
            try {
                // Get the full forecast from the repository
                val response = repository.getForecast(lat, lon)

                // Group the forecast data by date (to filter out only 5 days)
                val groupedByDate = response.list.groupBy {
                    // Extract date part (ignore time)
                    it.dt_txt.substring(0, 10)
                }

                // Process the grouped data into a list of `DailyForecast`
                val dailyForecast = groupedByDate.map { (date, forecasts) ->
                    val minTemp = forecasts.minOf { it.main.temp_min }
                    val maxTemp = forecasts.maxOf { it.main.temp_max }

                    // Find the forecast closest to noon (12:00)
                    val noonForecast = forecasts.find { it.dt_txt.contains("12:00:00") } ?: forecasts[0]

                    DailyForecast(
                        date = date,
                        minTemp = minTemp,
                        maxTemp = maxTemp,
                        iconAtNoon = noonForecast.weather.firstOrNull()?.icon ?: ""
                    )
                }

                // Update the state with the processed daily forecast
                _uiState.update {
                    it.copy(dailyForecast = dailyForecast.take(5))
                }
            } catch (e: Exception) {
                // Handle any errors (e.g., network or parsing issues)
                _uiState.update {
                    it.copy(dailyForecast = emptyList())
                }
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
                val application = (this[APPLICATION_KEY] as MainApplication)
                val weatherRepository = application.container.weatherRepository
                WeatherViewModel(weatherRepository)
            }
        }
    }
}