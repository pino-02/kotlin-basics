package com.example.ui2portfolio.network

import com.example.ui2portfolio.model.FootballTeam
import retrofit2.Response
import retrofit2.http.GET

interface FootballTeamApiService {

    @GET("footballTeams")
    suspend fun getFootballTeamList(): Response<List<FootballTeam>>
}