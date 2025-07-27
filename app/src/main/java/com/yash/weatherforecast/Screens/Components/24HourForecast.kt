package com.yash.weatherforecast.Screens.Components

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yash.weatherforecast.R
import com.yash.weatherforecast.viewmodel.ForeCastData

@Composable
fun TwoFourHourForecast(forecasts: List<ForeCastData>) {
    LazyRow(
        modifier = Modifier
            .padding(vertical = 8.dp)
            .fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(forecasts) { forecast ->
            val imageUrl = when (forecast.icon) {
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
            val icon = painterResource(imageUrl)
            ForecastCard(forecast.temp, icon, forecast.time)
        }
    }
}

@Composable
fun ForecastCard(temp: Double, icon: Painter, time: String,
                 isDarkTheme: Boolean = isSystemInDarkTheme()
) {
    Column(
        modifier = Modifier
            .width(80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "${temp}°C",
            color = if(isDarkTheme) Color.White else Color.Black,
            fontSize = 16.sp
        )
        Image(
            painter = icon,
            contentDescription = "Weather Icon",
            modifier = Modifier
                .size(50.dp)
                .padding(vertical = 4.dp)
        )
        Text(
            text = time,
            color = if(isDarkTheme) Color.White else Color.Black,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHourlyForecast() {
    val dummyForecasts = listOf(
        ForeCastData(time = "10:00 AM", temp = 25.0, icon = "01d"),
        ForeCastData(time = "11:00 AM", temp = 26.5, icon = "02d"),
        ForeCastData(time = "12:00 PM", temp = 28.0, icon = "03d"),
        ForeCastData(time = "1:00 PM", temp = 29.0, icon = "04d"),
        ForeCastData(time = "2:00 PM", temp = 30.0, icon = "01d"),
        ForeCastData(time = "3:00 PM", temp = 31.2, icon = "10d"),
        ForeCastData(time = "4:00 PM", temp = 30.5, icon = "09d"),
        ForeCastData(time = "5:00 PM", temp = 28.9, icon = "11d"),
        ForeCastData(time = "6:00 PM", temp = 27.4, icon = "13d"),
        ForeCastData(time = "7:00 PM", temp = 26.1, icon = "50d")
    )
    TwoFourHourForecast(dummyForecasts)
}
