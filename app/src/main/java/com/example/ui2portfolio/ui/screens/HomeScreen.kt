package com.example.ui2portfolio.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui2portfolio.R
import com.example.ui2portfolio.model.FootballLeague

@Composable
fun HomeScreen(
    footballLeagueUiState: FootballLeagueUiState,
    onDeleteClick: (FootballLeague) -> Unit,
    onOpenClick: (String) -> Unit,
    onCreateClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onCreateClick() },
                containerColor = Color.Cyan
            ) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Floating action button.")
            }
        }
    ) { it ->
        Column(modifier = Modifier.padding(it)) {
            when (footballLeagueUiState) {
                is FootballLeagueUiState.Error -> Text(text = "Error")
                is FootballLeagueUiState.Loading -> Text(text = "Loading")
                is FootballLeagueUiState.Success -> LazyColumn(
                    modifier = modifier
                ){
                    items(footballLeagueUiState.footballLeagues) {
                        LeagueItem(
                            footballLeague = it,
                            onDeleteClick = onDeleteClick,
                            onOpenClick = onOpenClick,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LeagueItem(
    footballLeague: FootballLeague,
    onDeleteClick: (FootballLeague) -> Unit,
    onOpenClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMedium
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, start = 8.dp, end = 8.dp),
                verticalAlignment = Alignment.CenterVertically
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
                        .size(64.dp)
                        .padding(8.dp)
                )
                Text(
                    text = footballLeague.name,
                    style = MaterialTheme.typography.displayMedium,
                    modifier = Modifier.padding(start = 16.dp)
                )
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                        contentDescription = stringResource(R.string.expand_button_league_buttons)
                    )
                }
            }
            if (expanded) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp, start = 8.dp, end = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { onDeleteClick(footballLeague) }) {
                        Text(
                            text = stringResource(R.string.delete_button),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                    Button(onClick = { onOpenClick(footballLeague.id) }) {
                        Text(
                            text = stringResource(R.string.open_button),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }
}