package com.example.weatherlynajiproject.data.model

import androidx.annotation.DrawableRes

data class Weather(
    val cityName : String,
    val currentTemperature: Int,
    val weatherCondition: String,
    val maxTemperature: Int,
    val minTemperature: Int,
    val humidity: Int,
    val windSpeed: Int,
    val visibility: Int,
    @DrawableRes val statusIcon: Int
)