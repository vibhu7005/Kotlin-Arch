package com.example.general.data

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

data class PokeMonResponse(
    val results: List<PokemonDto>,
    val next : String
)

interface ApiService {
    @GET("pokemon")
    suspend fun fetchPokemonList(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): PokeMonResponse
}
