package com.example.weatherlynajiproject.ui.components

import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherlynajiproject.data.model.Forecast
import com.example.weatherlynajiproject.ui.theme.Navy

@Composable
fun HourlyForecast(forecast: List<Forecast>){
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Hourly Forecast",
            fontWeight = FontWeight.SemiBold ,
            fontSize = 20.sp,
            color = Navy
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(forecast,){ item ->
                ForecastItem(item)
            }
        }
    }
}