package com.programacionmovilprimeraapp.pokedex.domain

data class DetailModel(
    val id: Int,
    val name: String,
    val weight: Int,
    val height: Int,
    val baseExperience: Int,
    val types: List<String>,
    val abilities: List<String>,
    val stats: List<StatsInfo>,
    val sprite: String,
    val shinySprite: String
)

data class StatsInfo(
    val name: String,
    val baseStat: Int
)