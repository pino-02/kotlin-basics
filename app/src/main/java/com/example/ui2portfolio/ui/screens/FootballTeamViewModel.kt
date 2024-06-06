package com.example.ui2portfolio.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ui2portfolio.data.FootballTeamRepository
import com.example.ui2portfolio.model.FootballTeam
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface FootballTeamUiState {
    data class Success(val footballTeams: List<FootballTeam>) : FootballTeamUiState
    object Loading : FootballTeamUiState
    object Error : FootballTeamUiState
}

@HiltViewModel
class FootballTeamViewModel @Inject constructor(private val footballTeamRepository: FootballTeamRepository) :
    ViewModel() {

    var footballTeamUiState: FootballTeamUiState by mutableStateOf(FootballTeamUiState.Loading)
        private set

    init {
        getFootballTeams()
    }
    fun getFootballTeams() {
        viewModelScope.launch {
            try {
                val listResult = footballTeamRepository.getFootballTeamList()

                footballTeamUiState = FootballTeamUiState.Success(listResult)
            } catch (e: Exception) {
                footballTeamUiState = FootballTeamUiState.Error
                Log.e("getFootballTeams", "Error getting football teams", e)
            }
        }
    }
}