package com.yash.weatherforecast.viewmodel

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
    var sunset : String = ""

    )
