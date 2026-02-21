package com.example.general.presenter

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.AsyncImage
import com.example.general.data.PokemonRepositoryImpl
import com.example.general.data.RetrofitInstance
import com.example.general.domain.FetchPaginatedPokemonUseCase
import com.example.general.domain.FetchPokemonUseCase
import com.example.general.ui.theme.GeneralTheme

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: PokemonViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val apiService = RetrofitInstance.apiService
        val repo = PokemonRepositoryImpl(apiService)
        val useCase = FetchPaginatedPokemonUseCase(repo)
        val factory = GenericViewModelFactory(PokemonViewModel::class.java) {
            PokemonViewModel(useCase)
        }
        viewModel = ViewModelProvider(this, factory)[PokemonViewModel::class.java]
        enableEdgeToEdge()
        setContent {
            GeneralTheme {
                PaginatedPokemonList(viewModel)

//                val uiState = viewModel.uiState.collectAsState().value
//                when (uiState) {
//                    PokemonScreenUiState.Idle -> {}
//                    PokemonScreenUiState.Loading -> {
//                        Text(text = "Loading")
//                    }
//
//                    is PokemonScreenUiState.Success -> LazyVerticalGrid(columns = GridCells.Fixed(2)) {
//                        items(items = uiState.pokemonList, key = {it.name}) { pokemon ->
//                            AsyncImage(
//                                modifier = Modifier.size(200.dp),
//                                model = pokemon.url,
//                                contentDescription = pokemon.name
//                            )
//                            Text(text = pokemon.name)
//                        }
//                    }
//                }
            }
        }
    }


    @Composable
    fun PaginatedPokemonList(viewModel: PokemonViewModel) {
        val pagingItems = viewModel.pagingDataFlow.collectAsLazyPagingItems()

        LazyColumn {
            items(count = pagingItems.itemCount) {index ->
                Text(pagingItems.get(index =  index)?.name.orEmpty())
            }
        }
    }
}