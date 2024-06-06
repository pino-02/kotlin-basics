package com.example.ui2portfolio.model

import kotlinx.serialization.Serializable

@Serializable
data class FootballTeam(
    val id: String,
    val name: String,
    val footballLeagueId: String,
    val city: String,
    val founded: String,
    val champion: Boolean,
    val trophies: Int,
    val stadium: String,
    val manager: String,
    val status: String
)

val footballTeams = listOf(
    FootballTeam(
        "1",
        "Manchester City",
        "1",
        "Manchester",
        "1880-04-23",
        true,
        9,
        "Etihad Stadium",
        "Pep Guardiola",
        "CHAMPION"
    ), FootballTeam(
        "2",
        "Liverpool FC",
        "1",
        "Liverpool",
        "1892-06-03",
        false,
        1,
        "Anfield",
        "Jurgen Klopp",
        "SAFE"
    ),FootballTeam(
        "3",
        "Real Madrid",
        "2",
        "Madrid",
        "1902-03-06",
        true,
        35,
        "Santiago Bernabeu",
        "Carlo Ancelotti",
        "SAFE"
    ),FootballTeam(
        "4",
        "FC Barcelona",
        "2",
        "Barcelona",
        "1899-11-29",
        true,
        27,
        "Camp Nou",
        "Xavi Hernandez",
        "CHAMPION"
    ),FootballTeam(
        "5",
        "Bayern Munich",
        "3",
        "Munich",
        "1900-02-27",
        true,
        33,
        "Allianz Arena",
        "Julian Nagelsmann",
        "SAFE"
    ),FootballTeam(
        "6",
        "Paris Saint-Germain",
        "5",
        "Paris",
        "1970-08-12",
        true,
        11,
        "Parc des Princes",
        "Mauricio Pochettino",
        "SAFE"
    ),FootballTeam(
        "7",
        "Sporting CP",
        "6",
        "Lisbon",
        "1906-07-01",
        true,
        19,
        "Estádio José Alvalade",
        "Ruben Amorim",
        "SAFE"
    ),FootballTeam(
        "8",
        "Ajax",
        "7",
        "Amsterdam",
        "1900-03-18",
        true,
        36,
        "Johan Cruyff Arena",
        "Erik ten Hag",
        "DEGRADATION"
    ),FootballTeam(
        "9",
        "Zenit Saint Petersburg",
        "8",
        "Saint Petersburg",
        "1925-05-25",
        true,
        8,
        "Gazprom Arena",
        "Sergei Semak",
        "SAFE"
    ),FootballTeam(
        "10",
        "Rangers",
        "9",
        "Glasgow",
        "1872-03-25",
        true,
        55,
        "Ibrox Stadium",
        "Steven Gerrard",
        "SAFE"
    )
)