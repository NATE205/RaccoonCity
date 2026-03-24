package com.example.raccooncity

import com.example.raccooncity.data.Game
import com.example.raccooncity.data.GameDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeGameDao : GameDao {

    private val games = mutableListOf<Game>()
    private val gamesFlow = MutableStateFlow<List<Game>>(emptyList())

    private fun emit() {
        gamesFlow.value = games.toList()
    }

    override fun getAllGames(): Flow<List<Game>> = gamesFlow

    override suspend fun insertGame(game: Game) {
        val nextId = if (games.isEmpty()) 1 else (games.maxOf { it.id } + 1)
        games.add(game.copy(id = nextId))
        emit()
    }

    override suspend fun updateGame(game: Game) {
        val index = games.indexOfFirst { it.id == game.id }
        if (index != -1) {
            games[index] = game
            emit()
        }
    }

    override suspend fun deleteGame(game: Game) {
        games.removeAll { it.id == game.id }
        emit()
    }

    override fun getFavoriteGames(): Flow<List<Game>> {
        return gamesFlow.map { list -> list.filter { it.isFavorite } }
    }
}
