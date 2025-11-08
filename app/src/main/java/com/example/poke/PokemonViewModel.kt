package com.example.poke

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PokemonViewModel(private val api: PokeApiService): ViewModel() {
    private val _pokemons = MutableStateFlow<List<PokemonBrief>>(emptyList())
    val pokemons: StateFlow<List<PokemonBrief>> = _pokemons

    fun load() {
        viewModelScope.launch {
            try {
                val resp = api.listPokemons()
                _pokemons.value = resp.results
            } catch (e: Exception) {
                // manejar error
            }
        }
    }
}
