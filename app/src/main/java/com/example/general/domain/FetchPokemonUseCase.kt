package com.example.general.domain

import retrofit2.http.Query

class FetchPokemonUseCase(private val repo : PokemonRepository) {
    suspend operator fun invoke() : Result<List<Pokemon>> = repo.fetchPokemonList()
}