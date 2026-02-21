package com.example.general.domain

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    suspend fun fetchPokemonList(query : Int, limit : Int) : Result<List<Pokemon>>

     fun fetchPaginatedPokemonList(query : Int, limit : Int) : Flow<PagingData<Pokemon>>
}