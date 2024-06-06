package com.example.ui2portfolio.di

import com.example.ui2portfolio.data.FootballLeagueRepository
import com.example.ui2portfolio.data.FootballTeamRepository
import com.example.ui2portfolio.data.NetworkFootballLeagueRepository
import com.example.ui2portfolio.data.NetworkFootballTeamRepository
import com.example.ui2portfolio.network.FootballLeagueApiService
import com.example.ui2portfolio.network.FootballTeamApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    private val BASE_URL = "http://10.0.2.2:3000/"

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
            .baseUrl(BASE_URL)
            .build()
    }

    @Provides
    @Singleton
    fun provideFootballLeagueApiService(retrofit: Retrofit): FootballLeagueApiService {
        return retrofit.create(FootballLeagueApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideLeagueRepository(footballLeagueApiService: FootballLeagueApiService): FootballLeagueRepository {
        return NetworkFootballLeagueRepository(footballLeagueApiService)
    }

    @Provides
    @Singleton
    fun provideFootballTeamApiService(retrofit: Retrofit): FootballTeamApiService {
        return retrofit.create(FootballTeamApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideTeamRepository(footballTeamApiService: FootballTeamApiService): FootballTeamRepository {
        return NetworkFootballTeamRepository(footballTeamApiService)
    }
}