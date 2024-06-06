@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.ui2portfolio.ui.screens

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui2portfolio.R


enum class FootballLeagueScreen(@StringRes val title: Int) {
    Home(title = R.string.app_name),
    Detail(title = R.string.details_league),
    CreateFootballLeague(title = R.string.create_league)
}

@Composable
fun FootballLeagueAppBar(
    currentScreen: FootballLeagueScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row {
        TopAppBar(
            title = { Text(stringResource(currentScreen.title)) },
            modifier = modifier,
            navigationIcon = {
                if (canNavigateBack) {
                    IconButton(onClick = navigateUp) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                }
            }
        )
    }
}

@Composable
fun FootballLeagueApp(
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentScreen = FootballLeagueScreen.valueOf(
        backStackEntry?.destination?.route?.substringBefore('/') ?: FootballLeagueScreen.Home.name
    )
    val footballLeagueViewModel: FootballLeagueViewModel = hiltViewModel()
    val footballTeamViewModel: FootballTeamViewModel = hiltViewModel()

    Scaffold(
        topBar = {
            FootballLeagueAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = FootballLeagueScreen.Home.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = FootballLeagueScreen.Home.name) {
                HomeScreen(
                    footballLeagueUiState = footballLeagueViewModel.footballLeagueUiState,
                    onDeleteClick = { footballLeague ->
                        footballLeagueViewModel.deleteFootballLeague(
                            footballLeague
                        )
                    },
                    onOpenClick = { id -> navController.navigate("${FootballLeagueScreen.Detail.name}/$id") },
                    onCreateClick = { navController.navigate(FootballLeagueScreen.CreateFootballLeague.name) }
                )
            }
            composable(route = "${FootballLeagueScreen.Detail.name}/{id}") { navBackStackEntry ->
                val footballLeagueId = navBackStackEntry.arguments?.getString("id")
                DetailScreen(
                    footballLeagueUiState = footballLeagueViewModel.footballLeagueUiState,
                    footballTeamUiState = footballTeamViewModel.footballTeamUiState,
                    footballLeagueId = footballLeagueId ?: "0",
                    onUpdateClick = { footballLeague, newName ->
                        footballLeagueViewModel.setName(footballLeague, newName)
                    }
                )
            }
            composable(route = FootballLeagueScreen.CreateFootballLeague.name) {
                CreateLeagueScreen(onSaveClick = { newFootballLeague ->
                    footballLeagueViewModel.addFootballLeague(newFootballLeague)
                    navController.popBackStack()
                })
            }
        }
    }
}