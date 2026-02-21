package com.example.general.domain

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import retrofit2.http.Query

class FetchPokemonUseCase(private val repo : PokemonRepository) {
    suspend operator fun invoke(query: Int, limit : Int) : Result<List<Pokemon>> = repo.fetchPokemonList(query, limit)
}

class FetchPaginatedPokemonUseCase(private val repo : PokemonRepository) {
     operator fun invoke(query: Int, limit : Int) : Flow<PagingData<Pokemon>> = repo.fetchPaginatedPokemonList(query, limit)
}

