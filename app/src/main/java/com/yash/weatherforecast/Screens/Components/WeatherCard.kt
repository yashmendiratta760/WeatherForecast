package com.yash.weatherforecast.Screens.Components

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yash.weatherforecast.R
import com.yash.weatherforecast.viewmodel.ForeCastData

@Composable
fun WeatherCard(
    city: String,
    iconCode: String,
    MinTemp: String,
    MaxTemp: String,
    Feelslike: String,
    WindSpeed: String,
    Rain: String,
    Sunrise: String,
    Sunset: String,
    temp: String,
    forecasts: List<ForeCastData>,
    isDarkTheme: Boolean = isSystemInDarkTheme()
) {
    Column {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // City name - large but not overwhelming
            Text(
                text = city,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold,
                color =  if (isDarkTheme) Color.White else Color.Black
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Current temperature - bold and noticeable
            Text(
                text = "$temp°C",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color =  if (isDarkTheme) Color.White else Color.Black
            )

            // Icon mapping
            val imageUrl = when (iconCode) {
                "01d" -> R.drawable._1d
                "02d" -> R.drawable._2d
                "03d" -> R.drawable._3d
                "04d" -> R.drawable._4d
                "09d" -> R.drawable._9d
                "10d" -> R.drawable._10d
                "11d" -> R.drawable.a
                "13d" -> R.drawable.b
                "50d" -> R.drawable.c
                "01n" -> R.drawable.moooooooonn
                "02n" -> R.drawable._2n
                "10n" -> R.drawable._0n
                "03n" -> R.drawable._3d
                "04n" -> R.drawable._4d
                "09n" -> R.drawable._9d
                "11n" -> R.drawable.a
                "13n" -> R.drawable.b
                "50n" -> R.drawable.c
                else -> R.drawable.load
            }

            // Weather icon - slightly reduced for better scaling
            Image(
                painter = painterResource(imageUrl),
                contentDescription = null,
                modifier = Modifier.size(150.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        TwoFourHourForecast(forecasts = forecasts)

        // Weather metrics cards
        UiValueCard(valueName = "Temp Min", value = "$MinTemp°C")
        UiValueCard(valueName = "Temp Max", value = "$MaxTemp°C")
        UiValueCard(valueName = "Feels like", value = "$Feelslike°C")
        UiValueCard(valueName = "Wind Speed", value = WindSpeed)
        UiValueCard(valueName = "Rain", value = Rain)
        UiValueCard(valueName = "Sunrise", value = Sunrise)
        UiValueCard(valueName = "Sunset", value = Sunset)
    }
}
