package com.example.general.domain

interface PokemonRepository {
    fun fetchPokemonList() : Result<List<Pokemon>>
}