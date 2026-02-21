package com.example.general.presenter

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.example.general.data.RetrofitInstance.apiService
import com.example.general.domain.FetchPokemonUseCase
import com.example.general.domain.GetPokemonPagingUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PokemonViewModel(
    private val getPokemonPagingUseCase: GetPokemonPagingUseCase,
    private val fetchPokemonUseCase: FetchPokemonUseCase? = null // Keep for backward compatibility
) : ViewModel() {

    val pagingDataFlow = getPokemonPagingUseCase().cachedIn(viewModelScope)
    private val _uiState = MutableStateFlow<PokemonScreenUiState>(PokemonScreenUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        Log.d("vaibhav", "viewmodel initialized")
//        fetchPokemon()
    }
}