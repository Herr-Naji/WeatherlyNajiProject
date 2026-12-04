package com.example.weatherlynajiproject.data.model

import androidx.annotation.DrawableRes

data class Forecast(
    val time: String,
    val temperature : Int,
    val weatherConditions : String,
    @DrawableRes val statusIcon: Int
)
