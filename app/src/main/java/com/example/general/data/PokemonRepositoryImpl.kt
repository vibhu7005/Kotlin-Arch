package com.example.general.data

import com.example.general.domain.Pokemon
import com.example.general.domain.PokemonRepository

class PokemonRepositoryImpl(private val apiService: ApiService) : PokemonRepository {

    override suspend fun fetchPokemonList(): Result<List<Pokemon>> = runCatching {
        apiService.fetchPokemonList().results.map { it.toPokemon() }
    }
}