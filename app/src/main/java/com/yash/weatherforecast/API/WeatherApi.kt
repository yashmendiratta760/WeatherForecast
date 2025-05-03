package com.yash.weatherforecast.API

import com.yash.weatherforecast.data.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi
{
    @GET("weather")
    suspend fun getForecast(
        @Query("q") city:String,
        @Query("appid") apiId:String = "a7f7b34d5051980e22a3d2d3beffbe0e",
        @Query("units") units:String = "metric"
    ):WeatherResponse
}