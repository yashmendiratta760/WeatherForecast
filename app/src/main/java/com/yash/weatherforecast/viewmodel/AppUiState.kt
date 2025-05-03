package com.yash.weatherforecast.viewmodel

import com.yash.weatherforecast.data.Forecast
import com.yash.weatherforecast.data.WeatherResponse

data class AppUiState(
    var city:String= "Enter city name",
    var temp : Double = Double.NaN,
    var temp_max : Double = Double.NaN,
    var temp_min : Double = Double.NaN,
    var feels_like : Double = Double.NaN,
    var icon : String = "",
    var wind_speed : Double = Double.NaN,
    var rain : Double = Double.NaN,
    var sunrise  :String = "",
    var sunset : String = "",

    val forecasts: List<ForeCastData> = emptyList()

)

data class ForeCastData(
    val time:String = "",
    val icon:String = "",
    val temp:Double = 0.0
)
