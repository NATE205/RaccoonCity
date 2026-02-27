package com.example.raccooncity.data

data class Game(
    val id: Int,
    val title: String,
    val subtitle: String
)

val gameList = listOf(
    Game(1, "Halo Reach", "FPS Sci-Fi — Bungie"),
    Game(2, "Elden Ring", "Action RPG — FromSoftware"),
    Game(3, "Dark Souls 3", "Dark Fantasy RPG"),
    Game(4, "Expedition 33", "RPG Aventure futuriste"),
    Game(5, "Dying Light", "Survival Horror — Zombies"),
    Game(6, "Helldivers", "Co-op Shooter galactique")
)