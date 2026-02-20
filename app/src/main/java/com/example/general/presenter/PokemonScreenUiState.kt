package com.example.general.presenter

import com.example.general.domain.Pokemon

sealed class PokemonScreenUiState {
    data class Success(val pokemonList : List<Pokemon>) : PokemonScreenUiState()
    data object Loading : PokemonScreenUiState()
    data object Idle : PokemonScreenUiState()
}