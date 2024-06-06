package com.example.ui2portfolio.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui2portfolio.R
import com.example.ui2portfolio.data.Datasource
import com.example.ui2portfolio.model.FootballLeague
import com.example.ui2portfolio.model.FootballTeam

@Composable
fun DetailScreen(
    footballLeagueUiState: FootballLeagueUiState,
    footballTeamUiState: FootballTeamUiState,
    footballLeagueId: String,
    onUpdateClick: (FootballLeague, String) -> Unit
) {
    when (footballLeagueUiState) {
        is FootballLeagueUiState.Error -> Text(text = "Error")
        is FootballLeagueUiState.Loading -> Text(text = "Loading")
        is FootballLeagueUiState.Success -> {
            val footballLeague =
                footballLeagueUiState.footballLeagues.find { it.id == footballLeagueId }
            if (footballLeague != null) {
                ResultScreen(
                    footballLeague = footballLeague,
                    footballTeamUiState = footballTeamUiState,
                    onUpdateClick = onUpdateClick
                )
            } else {
                Text(text = "Football league not found")
            }
        }
    }
}

@Composable
fun ResultScreen(
    footballLeague: FootballLeague,
    footballTeamUiState: FootballTeamUiState,
    onUpdateClick: (FootballLeague, String) -> Unit
) {

    var nameInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(footballLeague.logo)
                .crossfade(true)
                .build(),
            error = painterResource(R.drawable.ic_broken_image),
            placeholder = painterResource(R.drawable.loading_img),
            contentDescription = stringResource(R.string.league_logo, footballLeague.name),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )

        FootballLeagueInfo(
            footballLeague = footballLeague,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )


        TextField(
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            value = nameInput,
            onValueChange = { nameInput = it },
            label = { Text(text = stringResource(R.string.text_field_label)) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

        Button(onClick = {
            onUpdateClick(footballLeague, nameInput)
            nameInput = ""
        }) {
            Text(
                text = stringResource(R.string.update_button),
                style = MaterialTheme.typography.labelSmall
            )
        }

        when (footballTeamUiState) {
            is FootballTeamUiState.Error -> Text(text = "Error")
            is FootballTeamUiState.Loading -> Text(text = "Loading")
            is FootballTeamUiState.Success -> LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                items(footballTeamUiState.footballTeams) { team ->
                    if (team.footballLeagueId == footballLeague.id) {
                        FootballTeamCard(footballTeam = team)
                    }
                }
            }
        }
    }
}

/* TODO: give font style */
@Composable
fun FootballLeagueInfo(footballLeague: FootballLeague, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.name, footballLeague.name),
                style = MaterialTheme.typography.labelSmall
            )
            Text(
                text = stringResource(R.string.country, footballLeague.country),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = stringResource(R.string.founded, footballLeague.founded),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = stringResource(
                    R.string.teams,
                    Datasource().countFootballTeams(footballLeague)
                ),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun FootballTeamCard(footballTeam: FootballTeam) {
    Card(
        modifier = Modifier
            .width(375.dp)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = footballTeam.name,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = footballTeam.city,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = footballTeam.manager,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = footballTeam.stadium,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}