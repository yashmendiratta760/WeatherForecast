package com.yash.weatherforecast.Screens.Components

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yash.weatherforecast.R
import com.yash.weatherforecast.ui.theme.Dark
import com.yash.weatherforecast.ui.theme.light

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Header(modifier: Modifier = Modifier,
           scrollBehaviour:TopAppBarScrollBehavior)
{
    val isDarkTheme = isSystemInDarkTheme()
    TopAppBar(
        title = {
            Row(modifier = modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center){
                Image(painter = painterResource(R.drawable.weather_icon_appbar),
                    contentDescription = "title image",
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(90.dp)
                        )
                Text(text = "Weather App",
                    fontSize = 35.sp,
                    modifier=Modifier.padding(end = 25.dp),
                    color = if(isDarkTheme) Color.White else Color.Black)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = if (isDarkTheme) Dark else light // 👈 Use your theme colors
        ),
        scrollBehavior = scrollBehaviour




    )
}
