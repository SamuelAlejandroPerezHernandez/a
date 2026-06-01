package com.programacionmovilprimeraapp.pokedex.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class PokedexWrapperDto(
    val count: Int,
    val next: String,
    val previous: String?,
    val results: List<PokedexDto>
)

@Serializable
data class PokedexDto(
    val name: String,
    val url: String
)