package com.example.general.presenter

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.general.data.ApiService
import com.example.general.domain.Pokemon

class PokemonPagingSource(
    private val apiService: ApiService,
    private val limit: Int
) : PagingSource<Int, Pokemon>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Pokemon> {
        val offset = params.key ?: 0 // Start at 0 if no key
        return try {
            val response = apiService.fetchPokemonList(offset = offset, limit = limit)
            val data = response.results.map { it.toPokemon() }

            LoadResult.Page(
                data = data,
                prevKey = if (offset == 0) null else offset - limit,
                nextKey = if (data.isEmpty()) null else offset + limit // Matches "next" structure
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Pokemon>): Int? = null

}


