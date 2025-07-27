package com.yash.weatherforecast

import android.app.Application
import com.yash.weatherforecast.Repository.AppContainer
import com.yash.weatherforecast.Repository.DefaultAppContainer

class MainApplication : Application()
{
    lateinit var  container: AppContainer
    override fun onCreate()
    {
        super.onCreate()
        container =DefaultAppContainer()
    }
}