package com.example.ui2portfolio.data

import com.example.ui2portfolio.model.FootballLeague
import com.example.ui2portfolio.model.FootballTeam
import com.example.ui2portfolio.model.footballTeams

class Datasource() {

    fun footballLeagueList(): Array<FootballLeague> {
        return arrayOf(
            FootballLeague(
                "1",
                "Premier League",
                "England",
                "1992-02-20",
                4.1,
                "https://upload.wikimedia.org/wikipedia/en/thumb/f/f2/Premier_League_Logo.svg/280px-Premier_League_Logo.svg.png"
            ), FootballLeague(
                "2",
                "La Liga",
                "Spain",
                "1929-02-28",
                3.4,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/54/LaLiga_EA_Sports_2023_Vertical_Logo.svg/800px-LaLiga_EA_Sports_2023_Vertical_Logo.svg.png"
            ), FootballLeague(
                "3",
                "Bundesliga",
                "Germany",
                "1963-08-24",
                4.5,
                "https://upload.wikimedia.org/wikipedia/en/thumb/d/df/Bundesliga_logo_%282017%29.svg/800px-Bundesliga_logo_%282017%29.svg.png"
            ), FootballLeague(
                "4",
                "Serie A",
                "Italy",
                "1898-03-25",
                2.9,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e9/Serie_A_logo_2022.svg/320px-Serie_A_logo_2022.svg.png"
            ), FootballLeague(
                "5",
                "Ligue 1",
                "France",
                "1932-06-11",
                3.6,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cd/Ligue_1_Uber_Eats_logo.svg/800px-Ligue_1_Uber_Eats_logo.svg.png"
            ), FootballLeague(
                "6",
                "Primeira Liga",
                "Portugal",
                "1934-07-01",
                3.1,
                "https://upload.wikimedia.org/wikipedia/commons/5/5f/Liga_Portugal_Betclic_2023.png"
            ), FootballLeague(
                "7",
                "Eredivisie",
                "Netherlands",
                "1956-08-19",
                3.3,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0f/Eredivisie_nieuw_logo_2017-.svg/230px-Eredivisie_nieuw_logo_2017-.svg.png"
            ), FootballLeague(
                "8",
                "Russian Premier League",
                "Russia",
                "2001-03-15",
                2.7,
                "https://upload.wikimedia.org/wikipedia/en/thumb/a/aa/Russian_Premier_League.svg/800px-Russian_Premier_League.svg.png"
            ), FootballLeague(
                "9",
                "Scottish Premiership",
                "Scotland",
                "1890-05-20",
                3.8,
                "https://upload.wikimedia.org/wikipedia/en/a/a1/Cinch_premiership.png"
            ), FootballLeague(
                "10",
                "Super Lig",
                "Turkey",
                "1959-04-25",
                3.4,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/8/86/Trendyol_super_lig_logo.svg/800px-Trendyol_super_lig_logo.svg.png"
            ), FootballLeague(
                "11",
                "Brasileirão",
                "Brazil",
                "1971-08-07",
                4.3,
                "https://upload.wikimedia.org/wikipedia/en/thumb/0/04/Campeonato_Brasileiro_S%C3%A9rie_A.png/210px-Campeonato_Brasileiro_S%C3%A9rie_A.png"
            ), FootballLeague(
                "12",
                "Argentine Primera División",
                "Argentina",
                "1891-02-21",
                4.1,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/9/92/Logo_de_la_Liga_Profesional_de_F%C3%BAtbol_de_Argentina.svg/1024px-Logo_de_la_Liga_Profesional_de_F%C3%BAtbol_de_Argentina.svg.png"
            ), FootballLeague(
                "13",
                "J1 League",
                "Japan",
                "1993-05-15",
                3.2,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a8/Meiji_Yasuda_J1_League_logo.svg/1280px-Meiji_Yasuda_J1_League_logo.svg.png"
            ), FootballLeague(
                "14",
                "K League 1",
                "South Korea",
                "1983-02-11",
                3.5,
                "https://upload.wikimedia.org/wikipedia/en/thumb/2/2d/K_League_1.svg/800px-K_League_1.svg.png"
            ), FootballLeague(
                "15",
                "Chinese Super League",
                "China",
                "2004-02-01",
                4.6,
                "https://upload.wikimedia.org/wikipedia/en/thumb/8/8e/Chinese_Super_League.svg/1024px-Chinese_Super_League.svg.png"
            )
        )
    }

    fun countFootballTeams(footballLeague: FootballLeague): Int {
        var counter = 0
        footballTeams.forEach {
            if (it.footballLeagueId == footballLeague.id) {
                counter++
            }
        }
        return counter
    }

    fun getTeamsByLeague(leagueId: String): List<FootballTeam> {
        return footballTeams.filter { it.footballLeagueId == leagueId }
    }

}