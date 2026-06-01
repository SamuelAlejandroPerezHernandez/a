package com.programacionmovilprimeraapp.pokedex.data.repository

import com.programacionmovilprimeraapp.pokedex.data.dto.PokedexDto
import com.programacionmovilprimeraapp.pokedex.data.dto.PokedexWrapperDto
import com.programacionmovilprimeraapp.pokedex.data.dto.PokemonDetailDto
import com.programacionmovilprimeraapp.pokedex.data.mapper.toDetailModel
import com.programacionmovilprimeraapp.pokedex.data.mapper.toPokedexModel
import com.programacionmovilprimeraapp.pokedex.data.remote.KtorClient
import com.programacionmovilprimeraapp.pokedex.domain.DetailModel
import com.programacionmovilprimeraapp.pokedex.domain.PokedexModel
import com.programacionmovilprimeraapp.pokedex.domain.Repository
import io.ktor.client.call.body
import io.ktor.client.request.get

class PokedexApiRepository: Repository {
    override suspend fun getPokedexList(): List<PokedexModel>{
        val response: PokedexWrapperDto = KtorClient.client
            .get("pokemon?limit=20&offset=0")
            .body()
        return response.results.map{ it.toPokedexModel() }
    }

    override suspend fun getPokemon(id: Int): DetailModel{
        val response: PokemonDetailDto = KtorClient.client
            .get("pokemon/${id}")
            .body()
        return response.toDetailModel()
    }
}