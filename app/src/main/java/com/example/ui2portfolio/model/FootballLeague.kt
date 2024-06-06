package com.example.ui2portfolio.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FootballLeague(
    val id: String,
    var name: String,
    val country: String,
    val founded: String,
    val averageGoalsPerGame: Double,
    @SerialName("logo") val logo: String,
)
