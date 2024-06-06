package com.example.ui2portfolio.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ui2portfolio.model.NewFootballLeague

@Composable
fun CreateLeagueScreen(
    onSaveClick: (NewFootballLeague) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }
    var founded by remember { mutableStateOf("") }
    var averageGoalsPerGame by remember { mutableStateOf("") }
    var logoUrl by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        TextField(
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            value = country,
            onValueChange = { country = it },
            label = { Text("Country") },
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            value = founded,
            onValueChange = { founded = it },
            label = { Text("Founded") },
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = averageGoalsPerGame,
            onValueChange = { averageGoalsPerGame = it },
            label = { Text("Average goals per game") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            )
        )
        TextField(
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            value = logoUrl,
            onValueChange = { logoUrl = it },
            label = { Text("Logo URL") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (
                    name.isNotEmpty() &&
                    country.isNotEmpty() &&
                    founded.isNotEmpty() &&
                    averageGoalsPerGame.isNotEmpty() &&
                    logoUrl.isNotEmpty()
                ) {
                    val newFootballLeague = NewFootballLeague(
                        name = name,
                        country = country,
                        founded = founded,
                        averageGoalsPerGame = averageGoalsPerGame.toDoubleOrNull() ?: 0.0,
                        logo = logoUrl
                    )
                    onSaveClick(newFootballLeague)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }
    }
}