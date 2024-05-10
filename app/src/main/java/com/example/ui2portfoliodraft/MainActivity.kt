package com.example.ui2portfoliodraft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui2portfoliodraft.data.Datasource
import com.example.ui2portfoliodraft.model.FootballLeague
import com.example.ui2portfoliodraft.model.FootballTeam
import com.example.ui2portfoliodraft.model.footballTeams
import com.example.ui2portfoliodraft.ui.theme.UI2PortfolioDraftTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UI2PortfolioDraftTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FootballLeagueApp()
                }
            }
        }
    }
}

@Composable
fun FootballLeagueApp() {
    val footballLeagues = Datasource().loadFootballLeagues()
    var index by remember { mutableStateOf(0) }
    var nameInput by remember { mutableStateOf(footballLeagues[index].name) }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = painterResource(footballLeagues[index].logo),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )
        Row {
            Text(text = "Name: ")
            TextField(
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Done
                ),
                value = nameInput,
                onValueChange = { nameInput = it }
            )
        }

        Text(text = "Country: ${footballLeagues[index].country}")
        Text(text = "Founded: ${footballLeagues[index].founded}")
        Text(text = "Number of teams: ${Datasource().countFootballTeams(index)}")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = {
                if (index == 0) {
                    index = footballLeagues.size - 1
                } else {
                    index--
                }
                nameInput = footballLeagues[index].name
            }) {
                Text(text = "Previous")
            }
            Button(onClick = { footballLeagues[index].name = nameInput }) {
                Text(text = "Update")
            }
            Button(onClick = {
                if (index == footballLeagues.size - 1) {
                    index = 0
                } else {
                    index++
                }
                nameInput = footballLeagues[index].name
            }) {
                Text(text = "Next")
            }
        }
        LazyColumn {
            items(footballTeams) {
                if (it.footballLeagueId == index){
                    FootballTeamCard(footballTeam = it)
                }
            }
        }
    }
}

@Composable
fun FootballTeamCard(footballTeam: FootballTeam, modifier: Modifier = Modifier) {
    Card {
        Column {
            Text(text = footballTeam.name)
            Text(text = footballTeam.city)
            Text(text = footballTeam.manager)
            Text(text = footballTeam.stadium)
        }
    }
}

@Preview
@Composable
fun PagePreview() {
    FootballLeagueApp()
}