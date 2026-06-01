package com.programacionmovilprimeraapp.pokedex.data.mapper

import com.programacionmovilprimeraapp.pokedex.data.dto.PokedexDto
import com.programacionmovilprimeraapp.pokedex.domain.PokedexModel

fun PokedexDto.toPokedexModel(): PokedexModel {

    val pokemonId = url.removeSuffix("/").split("/").last().toInt()

    return PokedexModel(
        id = pokemonId,
        name = name,
        image = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${pokemonId}.png"
    )
}