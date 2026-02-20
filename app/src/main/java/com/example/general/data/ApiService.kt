package com.example.general.data

import retrofit2.http.GET

data class PokeMonResponse(
    val results : List<PokemonDto>
)
interface ApiService {
    @GET("pokemon")
    fun fetchPokemonList() : PokeMonResponse
}
