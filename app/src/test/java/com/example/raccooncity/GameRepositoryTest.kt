package com.example.raccooncity

import com.example.raccooncity.data.Game
import com.example.raccooncity.data.GameRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GameRepositoryTest {

    @Test
    fun insert_addsGameToRepository() = runTest {
        val fakeDao = FakeGameDao()
        val repository = GameRepository(fakeDao)

        repository.insert(Game(title = "Halo Reach", subtitle = "FPS Sci-Fi"))

        val games = repository.allGames.first()

        assertEquals(1, games.size)
        assertEquals("Halo Reach", games[0].title)
    }

    @Test
    fun delete_removesGameFromRepository() = runTest {
        val fakeDao = FakeGameDao()
        val repository = GameRepository(fakeDao)

        repository.insert(Game(title = "Elden Ring", subtitle = "Action RPG"))
        val insertedGame = repository.allGames.first().first()

        repository.delete(insertedGame)

        val games = repository.allGames.first()

        assertTrue(games.isEmpty())
    }

    @Test
    fun update_canToggleFavorite() = runTest {
        val fakeDao = FakeGameDao()
        val repository = GameRepository(fakeDao)

        repository.insert(Game(title = "Dark Souls 3", subtitle = "Dark Fantasy RPG"))
        val insertedGame = repository.allGames.first().first()

        repository.update(insertedGame.copy(isFavorite = true))

        val favorites = repository.favoriteGames.first()

        assertEquals(1, favorites.size)
        assertTrue(favorites[0].isFavorite)
        assertEquals("Dark Souls 3", favorites[0].title)
    }
}

