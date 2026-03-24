package com.example.raccooncity.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.raccooncity.data.Game
import com.example.raccooncity.data.GameRepository
import com.example.raccooncity.data.SettingsDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GameViewModel(
    application: Application,
    private val repo: GameRepository
) : AndroidViewModel(application) {

    private val settingsDataStore = SettingsDataStore(application)

    val darkMode = settingsDataStore.darkModeFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        false
    )

    val showFavorites = settingsDataStore.showFavoritesFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        false
    )

    val games = combine(repo.allGames, showFavorites) { gamesList, favoritesOnly ->
        if (favoritesOnly) {
            gamesList.filter { it.isFavorite }
        } else {
            gamesList
        }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    init {
        seedGamesIfEmpty()
    }

    private fun seedGamesIfEmpty() {
        viewModelScope.launch {
            val currentGames = repo.allGames.first()
            if (currentGames.isEmpty()) {
                repo.insert(Game(title = "Halo Reach", subtitle = "FPS Sci-Fi — Bungie"))
                repo.insert(Game(title = "Elden Ring", subtitle = "Action RPG — FromSoftware"))
                repo.insert(Game(title = "Dark Souls 3", subtitle = "Dark Fantasy RPG"))
                repo.insert(Game(title = "Expedition 33", subtitle = "RPG Aventure futuriste"))
                repo.insert(Game(title = "Dying Light", subtitle = "Survival Horror — Zombies"))
                repo.insert(Game(title = "Helldivers", subtitle = "Co-op Shooter galactique"))
            }
        }
    }

    fun addGame(title: String, subtitle: String) {
        viewModelScope.launch {
            repo.insert(Game(title = title, subtitle = subtitle))
        }
    }

    fun deleteGame(game: Game) {
        viewModelScope.launch {
            repo.delete(game)
        }
    }

    fun toggleFavorite(game: Game) {
        viewModelScope.launch {
            repo.update(game.copy(isFavorite = !game.isFavorite))
        }
    }

    fun toggleTheme(value: Boolean) {
        viewModelScope.launch {
            settingsDataStore.setDarkMode(value)
        }
    }

    fun toggleFilter(value: Boolean) {
        viewModelScope.launch {
            settingsDataStore.setFavoritesFilter(value)
        }
    }
}

