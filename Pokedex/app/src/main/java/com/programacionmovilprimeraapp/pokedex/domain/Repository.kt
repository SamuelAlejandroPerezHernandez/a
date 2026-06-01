package com.programacionmovilprimeraapp.pokedex.domain

import kotlinx.coroutines.flow.Flow

interface Repository{
    suspend fun getPokedexList(): List<PokedexModel>
    suspend fun getPokemon(id: Int): DetailModel
}