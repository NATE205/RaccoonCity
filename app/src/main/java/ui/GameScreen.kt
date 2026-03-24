package com.example.raccooncity.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GameScreen(viewModel: GameViewModel) {
    val games by viewModel.games.collectAsState()
    val darkMode by viewModel.darkMode.collectAsState()
    val showFav by viewModel.showFavorites.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "RaccoonCity Games",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Dark Mode")
            Switch(
                checked = darkMode,
                onCheckedChange = { viewModel.toggleTheme(it) }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Favoris seulement")
            Switch(
                checked = showFav,
                onCheckedChange = { viewModel.toggleFilter(it) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.addGame("New Game", "Ajouté manuellement")
            }
        ) {
            Text("Ajouter un jeu")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(games) { game ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = game.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = game.subtitle,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row {
                            Button(onClick = { viewModel.toggleFavorite(game) }) {
                                Text(if (game.isFavorite) "Retirer favori" else "Favori")
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Button(onClick = { viewModel.deleteGame(game) }) {
                                Text("Supprimer")
                            }
                        }
                    }
                }
            }
        }
    }
}