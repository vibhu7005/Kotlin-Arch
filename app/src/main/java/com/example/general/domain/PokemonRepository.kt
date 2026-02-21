package com.example.general.domain

interface PokemonRepository {
    suspend fun fetchPokemonList(query : Int, limit : Int) : Result<List<Pokemon>>
}