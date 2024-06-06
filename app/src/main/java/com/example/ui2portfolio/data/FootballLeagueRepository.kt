package com.example.ui2portfolio.data

import com.example.ui2portfolio.model.FootballLeague
import com.example.ui2portfolio.model.NewFootballLeague
import com.example.ui2portfolio.network.FootballLeagueApiService
import retrofit2.HttpException
import java.io.IOException


interface FootballLeagueRepository {
    suspend fun getFootballLeagueList(): List<FootballLeague>
    suspend fun addFootballLeague(footballLeague: NewFootballLeague): FootballLeague?
    suspend fun deleteFootballLeague(id: String): Boolean
    suspend fun setName(footballLeague: FootballLeague): FootballLeague?
}

class NetworkFootballLeagueRepository(
    private val footballLeagueApiService: FootballLeagueApiService
) : FootballLeagueRepository {
    override suspend fun getFootballLeagueList(): List<FootballLeague> {
        try {
            val response = footballLeagueApiService.getFootballLeagueList()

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

    override suspend fun addFootballLeague(footballLeague: NewFootballLeague): FootballLeague? {
        try {
            val response = footballLeagueApiService.addFootballLeague(footballLeague)

            if (response.isSuccessful) {
                return response.body()
            } else {
                throw HttpException(response)
            }
        } catch (e: IOException) {
            throw e
        } catch (e: HttpException) {
            throw e
        }
    }

    override suspend fun deleteFootballLeague(id: String): Boolean {
        try {
            val response = footballLeagueApiService.deleteFootballLeague(id)

            return response.isSuccessful
        } catch (e: IOException) {
            throw e
        } catch (e: HttpException) {
            throw e
        }
    }

    override suspend fun setName(footballLeague: FootballLeague): FootballLeague? {
        try {
            val response = footballLeagueApiService.setName(footballLeague.id, footballLeague)

            if (response.isSuccessful) {
                return response.body()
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