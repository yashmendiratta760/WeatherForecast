package com.yash.weatherforecast.Repository

import com.yash.weatherforecast.API.WeatherApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer
{
    val weatherRepository : NetworkWeatherRepository
}

class DefaultAppContainer : AppContainer
{
    val retrofit = Retrofit.Builder()
        .baseUrl("https://api.openweathermap.org/data/2.5/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitservice = retrofit.create(WeatherApi::class.java)
    override val weatherRepository: NetworkWeatherRepository by lazy {
        NetworkWeatherRepository(retrofitservice)
    }
}


