package com.example.ui2portfoliodraft.model

data class FootballTeam(
    val id: Int,
    val name: String,
    val footballLeagueId: Int,
    val city: String,
    val founded: String,
    val champion: Boolean,
    val trophies: Int,
    val stadium: String,
    val manager: String,
    val status: String
)
