package com.example.raccooncity.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class GameRepository(private val dao: GameDao) {

    val allGames: Flow<List<Game>> = dao.getAllGames()
    val favoriteGames = dao.getFavoriteGames()

    suspend fun insert(game: Game) = dao.insertGame(game)
    suspend fun update(game: Game) = dao.updateGame(game)
    suspend fun delete(game: Game) = dao.deleteGame(game)
}