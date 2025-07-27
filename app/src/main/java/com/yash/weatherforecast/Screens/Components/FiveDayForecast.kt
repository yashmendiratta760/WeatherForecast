package com.yash.weatherforecast.Screens.Components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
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

@Composable
fun FiveDayCard(date: String, mintemp: String, maxtemp: String, iconCode: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0x332E70FF)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Date (left)
            Text(
                text = date,
                fontSize = 16.sp,
                modifier = Modifier.weight(1f)
            )

            // Min/Max Temp (center)
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "$mintemp°C", fontSize = 13.sp)
                Spacer(modifier = Modifier.width(2.dp))
                Text(text = "/", fontSize = 13.sp)
                Spacer(modifier = Modifier.width(2.dp))
                Text(text = "$maxtemp°C", fontSize = 13.sp)
            }

            // Icon (right)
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
                "03n", "04n", "09n" -> R.drawable._3d
                "11n" -> R.drawable.a
                "13n" -> R.drawable.b
                "50n" -> R.drawable.c
                else -> R.drawable.load
            }

            Image(
                painter = painterResource(id = imageUrl),
                contentDescription = "Weather Icon",
                modifier = Modifier
                    .size(40.dp) // smaller, adaptive
                    .weight(0.5f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFiveDayCard() {
    FiveDayCard(
        date = "Fri, May 9",
        mintemp = "20",
        maxtemp = "30",
        iconCode = "10d"
    )
}
