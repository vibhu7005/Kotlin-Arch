package com.example.general.presenter

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.general.domain.FetchPokemonUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PokemonViewModel(private val fetchPokemonUseCase: FetchPokemonUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow<PokemonScreenUiState>(PokemonScreenUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        Log.d("vaibhav", "viewmodel initialized")
        fetchPokemon()
    }

    fun fetchPokemon(query : Int = 0, limit : Int = 20) {
        viewModelScope.launch {
            fetchPokemonUseCase(query, limit).onSuccess {
                Log.d("vaibhav", "fetchPokemon: $it")
                _uiState.value = PokemonScreenUiState.Success(it)
            }
                .onFailure {
                    Log.d("vaibhav", "fetchPokemonError: $it")
                    _uiState.value = PokemonScreenUiState.Idle
                }
        }
    }
}