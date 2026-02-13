package com.yash.weatherforecast.viewmodel

import com.yash.weatherforecast.data.Forecast
import com.yash.weatherforecast.data.WeatherResponse

data class AppUiState(
    var city:String= "",
    var temp : Double = Double.NaN,
    var temp_max : Double = Double.NaN,
    var temp_min : Double = Double.NaN,
    var feels_like : Double = Double.NaN,
    var icon : String = "",
    var wind_speed : Double = Double.NaN,
    var rain : Double = Double.NaN,
    var sunrise  :String = "",
    var sunset : String = "",

    val forecasts: List<ForeCastData> = emptyList(),
    val dailyForecast : List<DailyForecast> = emptyList()

)

data class ForeCastData(
    val time:String = "",
    val icon:String = "",
    val temp:Double = 0.0
)

data class DailyForecast(
    val date: String,
    val minTemp: Double,
    val maxTemp: Double,
    val iconAtNoon: String
)
