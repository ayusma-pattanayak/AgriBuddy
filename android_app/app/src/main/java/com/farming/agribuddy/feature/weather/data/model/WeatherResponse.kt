package com.farming.agribuddy.feature.weather.data.model

data class WeatherResponse( val temperature: Double,
                            val humidity: Int,
                            val rainChance: Int,
                            val windspeed: Double,
                            val description: String)
