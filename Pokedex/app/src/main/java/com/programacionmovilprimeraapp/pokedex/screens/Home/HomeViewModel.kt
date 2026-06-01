package com.programacionmovilprimeraapp.pokedex.screens.Home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.programacionmovilprimeraapp.pokedex.data.repository.PokedexApiRepository
import com.programacionmovilprimeraapp.pokedex.domain.PokedexModel
import com.programacionmovilprimeraapp.pokedex.domain.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel(){
    private val repository: Repository = PokedexApiRepository()

    private val _pokedex = MutableStateFlow<List<PokedexModel>>(emptyList())

    val pokdedex = _pokedex.asStateFlow()

    init {
        loadPokedex()
    }

    fun loadPokedex(){
        viewModelScope.launch{
            try{
                _pokedex.value = repository.getPokedexList()
            }catch(e: Exception){
                println("ERROR: ${e.message}")
            }
        }
    }
}