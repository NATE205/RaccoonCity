package com.example.raccooncity.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.raccooncity.data.gameList

@Composable
fun GameScreen(
    darkMode: Boolean,
    onToggleTheme: () -> Unit
) {

    var counter by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = "RaccoonCity Games",
                style = MaterialTheme.typography.headlineMedium
            )

            Switch(
                checked = darkMode,
                onCheckedChange = { onToggleTheme() }
            )
        }

        Spacer(Modifier.height(16.dp))

        Text("Score : $counter")

        Spacer(Modifier.height(8.dp))

        Row {

            Button(onClick = { counter++ }) {
                Text("+1")
            }

            Spacer(Modifier.width(8.dp))

            Button(onClick = { counter = 0 }) {
                Text("Reset")
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(gameList) { game ->
                GameItem(game.title, game.subtitle)
            }
        }
    }
}