package com.example.general.domain

class FetchPokemonUseCase(private val repo : PokemonRepository) {
    operator fun invoke() : Result<List<Pokemon>> = repo.fetchPokemonList()
}