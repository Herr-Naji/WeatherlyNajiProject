package com.example.weatherlynajiproject.data

import com.example.weatherlynajiproject.R
import com.example.weatherlynajiproject.data.model.Forecast
import com.example.weatherlynajiproject.data.model.Weather

object FakeWeatherData {
    val fakeCities = listOf(
        Weather(
            cityName = "Tehran",
            currentTemperature = 18,
            weatherCondition = "Sunny",
            maxTemperature = 22,
            minTemperature = 12,
            humidity = 35,
            windSpeed = 14,
            visibility = 10,
            statusIcon = R.drawable.sunny
        ),
        Weather(
            cityName = "Tabriz",
            currentTemperature = 8,
            weatherCondition = "Cloudy",
            maxTemperature = 12,
            minTemperature = 3,
            humidity = 65,
            windSpeed = 20,
            visibility = 7,
            statusIcon = R.drawable.rainy
        )
        ,
        Weather(
            cityName = "Rasht",
            currentTemperature = 14,
            weatherCondition = "Rainy",
            maxTemperature = 16,
            minTemperature = 10,
            humidity = 85,
            windSpeed = 12,
            visibility = 5,
            statusIcon = R.drawable.foggy
        )
        ,
        Weather(
            cityName = "Isfahan",
            currentTemperature = 20,
            weatherCondition = "Partly Cloudy",
            maxTemperature = 24,
            minTemperature = 14,
            humidity = 25,
            windSpeed = 9,
            visibility = 12,
            statusIcon = R.drawable.cloud
        )
        ,
        Weather(
            cityName = "Ahvaz",
            currentTemperature = 29,
            weatherCondition = "Clear",
            maxTemperature = 34,
            minTemperature = 23,
            humidity = 40,
            windSpeed = 16,
            visibility = 8,
            statusIcon = R.drawable.partly_cloudy_day
        ),
        Weather(
            cityName = "Shiraz",
            currentTemperature = 21,
            weatherCondition = "Foggy",
            maxTemperature = 25,
            minTemperature = 15,
            humidity = 70,
            windSpeed = 11,
            visibility = 4,
            statusIcon = R.drawable.sunny
        )
    )
    val fakeForecast = listOf(
        Forecast(
            time = "06:00 AM",
            temperature = 14,
            weatherConditions = "Sunny",
            statusIcon = R.drawable.sunny
        ),
        Forecast(
            time = "09:00 AM",
            temperature = 18,
            weatherConditions = "Partly Cloudy",
            statusIcon = R.drawable.partly_cloudy_day
        ),
        Forecast(
            time = "12:00 PM",
            temperature = 22,
            weatherConditions = "Cloudy",
            statusIcon = R.drawable.cloud
        ),
        Forecast(
            time = "06:00 PM",
            temperature = 19,
            weatherConditions = "Rainy",
            statusIcon = R.drawable.rainy
        ),
        Forecast(
            time = "09:00 PM",
            temperature = 15,
            weatherConditions = "Foggy",
            statusIcon = R.drawable.foggy
        ),
        Forecast(
            time = "06:00 AM",
            temperature = 14,
            weatherConditions = "Sunny",
            statusIcon = R.drawable.sunny
        ),
    )
}