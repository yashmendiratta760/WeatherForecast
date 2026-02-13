package com.yash.weatherforecast.Repository

import androidx.compose.runtime.clearCompositionErrors
import com.yash.weatherforecast.API.WeatherApi
import com.yash.weatherforecast.data.GeoLocation
import com.yash.weatherforecast.data.WeatherResponse

interface NetworkRepository
{

    suspend fun getForecast(lat:Double,lon: Double):WeatherResponse
    suspend fun getCoordinates(city:String):List<GeoLocation>
}

class NetworkWeatherRepository(private val weatherApi: WeatherApi) : NetworkRepository
{
    override suspend fun getCoordinates(city: String): List<GeoLocation> {
        return weatherApi.getCoordinates(city)
    }
    override suspend fun getForecast(lat: Double,lon: Double): WeatherResponse {
        return weatherApi.getForecast(lat=lat, lon = lon)
    }



}
