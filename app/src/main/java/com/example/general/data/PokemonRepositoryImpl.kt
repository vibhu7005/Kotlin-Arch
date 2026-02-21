package com.example.general.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.general.domain.Pokemon
import com.example.general.domain.PokemonRepository
import com.example.general.presenter.PokemonPagingSource
import kotlinx.coroutines.flow.Flow

class PokemonRepositoryImpl(private val apiService: ApiService) : PokemonRepository {

    override suspend fun fetchPokemonList(query : Int, limit : Int): Result<List<Pokemon>> = runCatching {
        apiService.fetchPokemonList(query, limit).results.map { it.toPokemon() }
    }

    override fun getPokemonPagingData(): Flow<PagingData<Pokemon>> {
        return Pager(
            config = PagingConfig(
                pageSize = 45,
                enablePlaceholders = false
            )
        ) {
            PokemonPagingSource(apiService, 45)
        }.flow
    }
}