package com.example.general.data

import com.example.general.domain.Pokemon

data class PokemonDto(val name : String, val url : String) {
    fun toPokemon() : Pokemon {
        return Pokemon(name, url)
    }
}