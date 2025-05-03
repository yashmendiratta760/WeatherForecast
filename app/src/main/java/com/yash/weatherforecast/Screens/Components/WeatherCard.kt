package com.yash.weatherforecast.Screens.Components

import android.security.keystore.StrongBoxUnavailableException
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.yash.weatherforecast.R
import com.yash.weatherforecast.viewmodel.ForeCastData


@Composable
fun WeatherCard(city:String,
                iconCode : String,
                MinTemp : String,
                MaxTemp:String,
                Feelslike:String,
                WindSpeed:String,
                Rain:String,
                Sunrise:String,
                Sunset:String,
                temp:String,
                forecasts: List<ForeCastData>)
{
    Column {
        Column(modifier = Modifier.fillMaxWidth(),horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = city, fontSize = 60.sp)
            Spacer(modifier = Modifier.padding(6.dp))
            Text(text = temp+"°C", fontSize = 60.sp,
                fontWeight = FontWeight.Bold
                )



            val imageUrl = when(iconCode){
                "01d" -> R.drawable._1d
                "02d" -> R.drawable._2d
                "03d" -> R.drawable._3d
                "04d" -> R.drawable._4d
                "09d" -> R.drawable._9d
                "10d" -> R.drawable._10d
                "11d" -> R.drawable.a
                "13d"->R.drawable.b
                "50d" -> R.drawable.c
                "01n" -> R.drawable.moooooooonn
                "02n" -> R.drawable._2n
                "10n" -> R.drawable._0n
                "03n" -> R.drawable._3d
                "04n" -> R.drawable._4d
                "09n" -> R.drawable._9d
                "11n" -> R.drawable.a
                "13n"->R.drawable.b
                "50n" -> R.drawable.c
                else -> R.drawable.load
            }

            Image(painter = painterResource(imageUrl), contentDescription = null,
                modifier = Modifier.size(200.dp))


        }
        Spacer(modifier = Modifier.padding(10.dp))
        TwoFourHourForecast(
            forecasts = forecasts
        )
        UiValueCard(valueName = "Temp Min", value = MinTemp+"°C")
        UiValueCard(valueName = "Temp Max", value = MaxTemp+"°C")
        UiValueCard(valueName = "Feels like", value = Feelslike+"°C")
        UiValueCard(valueName = "Wind Speed", value = WindSpeed)
        UiValueCard(valueName = "Rain", value = Rain)
        UiValueCard(valueName = "Sunrise", value = Sunrise)
        UiValueCard(valueName = "Sunset", value = Sunset)

    }
}
