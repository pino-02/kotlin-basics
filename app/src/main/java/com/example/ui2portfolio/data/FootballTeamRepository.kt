package com.example.ui2portfolio.data

import com.example.ui2portfolio.model.FootballTeam
import com.example.ui2portfolio.network.FootballTeamApiService
import retrofit2.HttpException
import java.io.IOException

interface FootballTeamRepository {
    suspend fun getFootballTeamList(): List<FootballTeam>
}

class NetworkFootballTeamRepository(private val footballTeamApiService: FootballTeamApiService): FootballTeamRepository {

    override suspend fun getFootballTeamList(): List<FootballTeam> {
        try {
            val response = footballTeamApiService.getFootballTeamList()

            if (response.isSuccessful) {
                return response.body() ?: emptyList()
            } else {
                throw HttpException(response)
            }
        } catch (e: IOException) {
            throw e
        } catch (e: HttpException) {
            throw e
        }
    }
}