package com.yash.weatherforecast.Screens.Components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yash.weatherforecast.R
import com.yash.weatherforecast.viewmodel.DailyForecast

//@Composable
//fun WeatherForecastGrid(dailyForecast: List<DailyForecast>) {
//    LazyVerticalGrid(
//        columns = GridCells.Fixed(1), // Number of columns (you can adjust this value)
//        modifier = Modifier.padding(8.dp),
//        contentPadding = PaddingValues(8.dp)
//    ) {
//        items(dailyForecast) { forecast ->
//
//        }
//    }
//}

@Composable
fun FiveDayCard(date: String, mintemp: String, maxtemp: String, iconCode: String) {
    Card(
        modifier = Modifier
            .padding(8.dp), // Adds space around each card
        colors = CardDefaults.cardColors(containerColor = Color(0x332E70FF)) // Set background color here
    ) {
        Row(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween, // Distribute content to left, center, and right
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Date (Left side)
            Text(
                text = date,
                fontSize = 20.sp,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp) // Padding to separate from min/max temps
            )

            // Min and Max Temperature (Center)
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f) // Ensures it takes equal space in the center
            ) {
                Text(
                    text = "$mintemp°C", fontSize = 22.sp
                )
                Text(text = "/", fontSize = 22.sp)
                Text(
                    text = "$maxtemp°C", fontSize = 22.sp
                )
            }

            // Weather Icon (Right side)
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

            // Weather Icon (Right side)
            Image(
                painter = painterResource(id = imageUrl),
                contentDescription = "Weather Icon",
                modifier = Modifier.size(50.dp) // Adjust size of the icon
            )
        }
    }
}




@Preview
@Composable
fun prevv()
{
    val dummyFiveDayForecast = listOf(
        DailyForecast(
            date = "Mon, May 5",
            minTemp = 18.0,
            maxTemp = 28.0,
            iconAtNoon = "10d"
        ),
        DailyForecast(
            date = "Tue, May 6",
            minTemp = 19.0,
            maxTemp = 29.0,
            iconAtNoon = "01d"
        ),
        DailyForecast(
            date = "Wed, May 7",
            minTemp = 17.0,
            maxTemp = 27.0,
            iconAtNoon = "02d"
        ),
        DailyForecast(
            date = "Thu, May 8",
            minTemp = 16.0,
            maxTemp = 26.0,
            iconAtNoon = "03d"
        ),
        DailyForecast(
            date = "Fri, May 9",
            minTemp = 20.0,
            maxTemp = 30.0,
            iconAtNoon = "04d"
        )
    )




}