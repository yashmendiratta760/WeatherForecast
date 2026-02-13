package com.yash.weatherforecast.API

import com.yash.weatherforecast.data.GeoLocation
import com.yash.weatherforecast.data.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi
{
    @GET("data/2.5/forecast")
    suspend fun getForecast(
        @Query("lat") lat:Double,
        @Query("lon") lon:Double,
        @Query("appid") apiId:String = "a7f7b34d5051980e22a3d2d3beffbe0e",
        @Query("units") units:String = "metric"
    ):WeatherResponse

    @GET("geo/1.0/direct")
    suspend fun getCoordinates(
        @Query("q") city:String,
        @Query("limit") limit:Int = 1,
        @Query("appid") apiId:String = "a7f7b34d5051980e22a3d2d3beffbe0e"

    ):List<GeoLocation>
}