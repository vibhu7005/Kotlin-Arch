package com.example.general.domain

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    suspend fun fetchPokemonList(query : Int, limit : Int) : Result<List<Pokemon>>
    fun getPokemonPagingData(): Flow<PagingData<Pokemon>>
}