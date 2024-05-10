package com.example.ui2portfoliodraft.model

import androidx.annotation.DrawableRes

data class FootballLeague(
    val id: Int,
    var name: String,
    val country: String,
    val founded: String,
    val averageGoalsPerGame: Double,
    @DrawableRes val logo: Int
)
