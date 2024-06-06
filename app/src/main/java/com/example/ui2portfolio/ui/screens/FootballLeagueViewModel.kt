package com.example.ui2portfolio.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ui2portfolio.data.FootballLeagueRepository
import com.example.ui2portfolio.model.FootballLeague
import com.example.ui2portfolio.model.NewFootballLeague
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface FootballLeagueUiState {
    data class Success(val footballLeagues: List<FootballLeague>) : FootballLeagueUiState
    object Loading : FootballLeagueUiState
    object Error : FootballLeagueUiState
}

@HiltViewModel
class FootballLeagueViewModel @Inject constructor(private val footballLeagueRepository: FootballLeagueRepository) : ViewModel() {

    var footballLeagueUiState: FootballLeagueUiState by mutableStateOf(FootballLeagueUiState.Loading)
        private set

    init {
        getFootballLeagues()
    }
    fun getFootballLeagues() {
        viewModelScope.launch {
            try {
                val listResult = footballLeagueRepository.getFootballLeagueList()

                footballLeagueUiState = FootballLeagueUiState.Success(listResult)
            } catch (e: Exception) {
                footballLeagueUiState = FootballLeagueUiState.Error
                Log.e("getFootballLeagues", "Error getting football leagues", e)
            }
        }
    }

    fun addFootballLeague(footballLeague: NewFootballLeague) {
        viewModelScope.launch {
            try {
                val addedFootballLeague = footballLeagueRepository.addFootballLeague(footballLeague)
                if (addedFootballLeague != null) {
                    getFootballLeagues()
                }
            } catch (e: Exception) {
                footballLeagueUiState = FootballLeagueUiState.Error
                Log.e("addFootballLeague", "Error adding football league", e)
            }
        }
    }

    fun deleteFootballLeague(footballLeague: FootballLeague) {
        viewModelScope.launch {
            try {
                val deleted = footballLeagueRepository.deleteFootballLeague(footballLeague.id)
                if (deleted) {
                    getFootballLeagues()
                }
            } catch (e: Exception) {
                footballLeagueUiState = FootballLeagueUiState.Error
                Log.e("deleteFootballLeague", "Error deleting football league", e)
            }
        }
    }

    fun setName(footballLeague: FootballLeague, newName: String) {
        viewModelScope.launch {
            try {
                footballLeague.name = newName
                val newFootballLeague: FootballLeague? = footballLeagueRepository.setName(footballLeague)
                if (newFootballLeague != null) {
                    getFootballLeagues()
                }
            } catch (e: Exception) {
                footballLeagueUiState = FootballLeagueUiState.Error
                Log.e("setName", "Error setting football league name", e)
            }
        }
    }
}