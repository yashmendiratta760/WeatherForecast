package com.yash.weatherforecast.Repository

import com.yash.weatherforecast.API.WeatherApi
import com.yash.weatherforecast.data.WeatherResponse

interface NetworkRepository
{

    suspend fun getForecast(city: String):WeatherResponse
}

class NetworkWeatherRepository(private val weatherApi: WeatherApi) : NetworkRepository
{
    override suspend fun getForecast(city: String): WeatherResponse {
        return weatherApi.getForecast(city)
    }



}
