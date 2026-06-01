package com.programacionmovilprimeraapp.pokedex.data.mapper

import com.programacionmovilprimeraapp.pokedex.data.dto.PokemonDetailDto
import com.programacionmovilprimeraapp.pokedex.data.dto.Stat
import com.programacionmovilprimeraapp.pokedex.domain.DetailModel
import com.programacionmovilprimeraapp.pokedex.domain.StatsInfo

fun PokemonDetailDto.toDetailModel(): DetailModel {
    return DetailModel(
        id = id,
        name = name,
        weight = weight,
        height = height,
        baseExperience = baseExperience,
        types = types.map{ it.type.name },
        abilities = abilities.map{ it.ability.name },
        stats = stats.map{ it.toStatInfo() },
        sprite = sprites.frontDefault,
        shinySprite = sprites.frontShiny
    )
}

fun Stat.toStatInfo(): StatsInfo {
    return StatsInfo(
        name = stat.name,
        baseStat = baseStat
    )
}