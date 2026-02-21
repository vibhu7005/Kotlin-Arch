package com.example.general.domain

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

class GetPokemonPagingUseCase(private val repository: PokemonRepository) {
    operator fun invoke(): Flow<PagingData<Pokemon>> {
        return repository.getPokemonPagingData()
    }
}

class FetchPokemonUseCase(private val repo : PokemonRepository) {
    suspend operator fun invoke(query: Int, limit : Int) : Result<List<Pokemon>> = repo.fetchPokemonList(query, limit)
}