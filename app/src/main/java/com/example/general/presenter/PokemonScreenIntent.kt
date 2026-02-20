package com.example.general.presenter

sealed class PokemonScreenIntent {
    data object RefreshPokemons : PokemonScreenIntent()
}

