package com.example.general.domain

interface PokemonRepository {
    suspend fun fetchPokemonList() : Result<List<Pokemon>>
}