package com.example.raccooncity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.room.Room
import com.example.raccooncity.data.AppDatabase
import com.example.raccooncity.data.GameRepository
import com.example.raccooncity.ui.GameScreen
import com.example.raccooncity.ui.GameViewModel
import com.example.raccooncity.ui.theme.RaccoonCityTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "game_db_v2"
        ).build()

        val repo = GameRepository(db.gameDao())
        val viewModel = GameViewModel(application, repo)

        setContent {
            val darkMode by viewModel.darkMode.collectAsState()

            RaccoonCityTheme(darkTheme = darkMode) {
                GameScreen(viewModel)
            }
        }
    }
}