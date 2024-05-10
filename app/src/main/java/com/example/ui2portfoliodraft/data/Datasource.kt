package com.example.ui2portfoliodraft.data

import com.example.ui2portfoliodraft.R
import com.example.ui2portfoliodraft.model.FootballLeague
import com.example.ui2portfoliodraft.model.FootballTeam
import com.example.ui2portfoliodraft.model.footballTeams

class Datasource() {

    fun loadFootballLeagues(): Array<FootballLeague> {
        return arrayOf(
            FootballLeague(
                1,
                "Premier League",
                "England",
                "1992-02-20",
                4.1,
                R.drawable.premier_league_logo
            ), FootballLeague(
                2,
                "La Liga",
                "Spain",
                "1929-02-28",
                3.4,
                R.drawable.laliga_2023_logo
            ), FootballLeague(
                3,
                "Bundesliga",
                "Germany",
                "1963-08-24",
                4.5,
                R.drawable.bundesliga_logo
            ), FootballLeague(
                4,
                "Serie A",
                "Italy",
                "1898-03-25",
                2.9,
                R.drawable.serie_a_logo
            ), FootballLeague(
                5,
                "Ligue 1",
                "France",
                "1932-06-11",
                3.6,
                R.drawable.ligue_1_uber_eats_logo
            ), FootballLeague(
                6,
                "Primeira Liga",
                "Portugal",
                "1934-07-01",
                3.1,
                R.drawable.liga_portugal_betclic
            ), FootballLeague(
                7,
                "Eredivisie",
                "Netherlands",
                "1956-08-19",
                3.3,
                R.drawable.eredivisie_logo
            ), FootballLeague(
                8,
                "Russian Premier League",
                "Russia",
                "2001-03-15",
                2.7,
                R.drawable.russian_premier_league
            ), FootballLeague(
                9,
                "Scottish Premiership",
                "Scotland",
                "1890-05-20",
                3.8,
                R.drawable.cinch_premiership
            ), FootballLeague(
                10,
                "Super Lig",
                "Turkey",
                "1959-04-25",
                3.4,
                R.drawable.trendyol_super_lig_logo
            ), FootballLeague(
                11,
                "Brasileirão",
                "Brazil",
                "1971-08-07",
                4.3,
                R.drawable.campeonato_brasileiro_s_rie_a
            ), FootballLeague(
                12,
                "Argentine Primera División",
                "Argentina",
                "1891-02-21",
                4.1,
                R.drawable.logo_de_la_liga_profesional_de_f_tbol_de_argentina
            ), FootballLeague(
                13,
                "J1 League",
                "Japan",
                "1993-05-15",
                3.2,
                R.drawable.meiji_yasuda_j1_league_logo
            ), FootballLeague(
                14,
                "K League 1",
                "South Korea",
                "1983-02-11",
                3.5,
                R.drawable.k_league_1
            ), FootballLeague(
                15,
                "Chinese Super League",
                "China",
                "2004-02-01",
                4.6,
                R.drawable.chinese_super_league
            )
        )
    }

    fun countFootballTeams(id: Int): Int {
        var counter = 0
        footballTeams.forEach {
            if (it.footballLeagueId == id) {
                counter++
            }
        }
        return counter
    }

}