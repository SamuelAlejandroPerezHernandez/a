package com.programacionmovilprimeraapp.pokedex.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val weight: Int,
    val height: Int,
    @SerialName("base_experience") val baseExperience: Int,
    val types: List<Types>,
    val stats: List<Stat>,
    val abilities: List<Ability>,
    val sprites: Sprite
)

//info de types
@Serializable
data class Types(
    val slot: Int,
    val type: TypeInfo
)

@Serializable
data class TypeInfo(
    val name: String,
    val url: String
)

//info de stats
@Serializable
data class Stat(
    @SerialName("base_stat") val baseStat: Int,
    val effort: Int,
    val stat: StatInfo
)

@Serializable
data class StatInfo(
    val name: String,
    val url: String
)


//ablities info
@Serializable
data class Ability(
    val ability: AbilityInfo,
    @SerialName("is_hidden") val isHidden: Boolean,
    val slot: Int
)

@Serializable
data class AbilityInfo(
    val name: String,
    val url: String
)

//sprites info
@Serializable
data class Sprite(
    @SerialName("front_default") val frontDefault: String,
    @SerialName("front_shiny") val frontShiny: String
)
























































