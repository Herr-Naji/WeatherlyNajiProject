package com.example.weatherlynajiproject.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weatherlynajiproject.data.FakeWeatherData
import com.example.weatherlynajiproject.ui.components.CurrentWeatherCard
import com.example.weatherlynajiproject.ui.components.HomeHeader
import com.example.weatherlynajiproject.ui.theme.Background

@Composable
fun HomeScreen() {
val weather = FakeWeatherData.fakeCities.first()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        HomeHeader(
            cityName = weather.cityName
        )

        CurrentWeatherCard(
            weather = weather
        )
    }
}