package com.example.general.presenter

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.example.general.data.RetrofitInstance.apiService
import com.example.general.domain.FetchPokemonUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PokemonViewModel(private val fetchPokemonUseCase: FetchPokemonUseCase) : ViewModel() {

    val pagingDataFlow = Pager(
        config = PagingConfig(pageSize = 45, enablePlaceholders = false)
    ) {
        PokemonPagingSource(apiService, 45)
    }.flow.cachedIn(viewModelScope)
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