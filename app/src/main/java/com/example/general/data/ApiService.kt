package com.example.general.data

import retrofit2.http.GET

data class PokeMonResponse(
    val results: List<PokemonDto>,
    val next : String
)

interface ApiService {
    @GET("pokemon")
    suspend fun fetchPokemonList(
    ): PokeMonResponse
}
