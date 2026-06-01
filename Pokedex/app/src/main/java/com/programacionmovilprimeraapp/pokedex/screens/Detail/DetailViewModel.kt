package com.programacionmovilprimeraapp.pokedex.screens.Detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.programacionmovilprimeraapp.pokedex.data.dto.PokemonDetailDto
import com.programacionmovilprimeraapp.pokedex.data.repository.PokedexApiRepository
import com.programacionmovilprimeraapp.pokedex.domain.DetailModel
import com.programacionmovilprimeraapp.pokedex.domain.PokedexModel
import com.programacionmovilprimeraapp.pokedex.domain.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel: ViewModel(){

    private val repository: Repository = PokedexApiRepository()

    private val _pokemonDetail = MutableStateFlow<DetailModel?>(null)

    val pokemon = _pokemonDetail.asStateFlow()

    fun loadPokemon(id: Int){
        viewModelScope.launch{
            _pokemonDetail.value = repository.getPokemon(id)
        }
    }
}