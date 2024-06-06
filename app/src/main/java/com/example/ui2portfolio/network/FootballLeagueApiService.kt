package com.example.ui2portfolio.network

import com.example.ui2portfolio.model.FootballLeague
import com.example.ui2portfolio.model.NewFootballLeague
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface FootballLeagueApiService {
    @GET("footballLeagues")
    suspend fun getFootballLeagueList(): Response<List<FootballLeague>>

    @POST("footballLeagues")
    suspend fun addFootballLeague(
        @Body footballLeague: NewFootballLeague
    ): Response<FootballLeague>

    @DELETE("footballLeagues/{id}")
    suspend fun deleteFootballLeague(
        @Path("id") id: String
    ): Response<Unit>

    @PUT("footballLeagues/{id}")
    suspend fun setName(
        @Path("id") id: String,
        @Body footballLeague: FootballLeague
    ): Response<FootballLeague>

}