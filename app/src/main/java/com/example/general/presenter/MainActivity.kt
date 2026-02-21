package com.example.general.presenter

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.lifecycle.ViewModelProvider
import coil3.compose.AsyncImage
import com.example.general.data.PokemonRepositoryImpl
import com.example.general.data.RetrofitInstance
import com.example.general.domain.FetchPokemonUseCase
import com.example.general.domain.GetPokemonPagingUseCase
import com.example.general.domain.Pokemon
import com.example.general.ui.theme.GeneralTheme

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: PokemonViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val apiService = RetrofitInstance.apiService
        val repo = PokemonRepositoryImpl(apiService)
        val getPagingUseCase = GetPokemonPagingUseCase(repo)
        val fetchUseCase = FetchPokemonUseCase(repo)
        val factory = GenericViewModelFactory(PokemonViewModel::class.java) {
            PokemonViewModel(getPagingUseCase, fetchUseCase)
        }
        viewModel = ViewModelProvider(this, factory)[PokemonViewModel::class.java]
        enableEdgeToEdge()
        setContent {
            GeneralTheme {
                PokemonPagingScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun PokemonPagingScreen(viewModel: PokemonViewModel) {
    val pokemonPagingItems = viewModel.pagingDataFlow.collectAsLazyPagingItems()
    
    Box(modifier = Modifier.fillMaxSize()) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(count = pokemonPagingItems.itemCount) { index ->
                val pokemon = pokemonPagingItems[index]
                if (pokemon != null) {
                    PokemonItem(pokemon = pokemon)
                }
            }
            
            pokemonPagingItems.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item {
                            LoadingItem()
                        }
                    }
                    loadState.append is LoadState.Loading -> {
                        item {
                            LoadingItem()
                        }
                    }
                    loadState.refresh is LoadState.Error -> {
                        val e = pokemonPagingItems.loadState.refresh as LoadState.Error
                        item {
                            ErrorItem(
                                message = e.error.localizedMessage ?: "Unknown error",
                                onRetry = { retry() }
                            )
                        }
                    }
                    loadState.append is LoadState.Error -> {
                        val e = pokemonPagingItems.loadState.append as LoadState.Error
                        item {
                            ErrorItem(
                                message = e.error.localizedMessage ?: "Unknown error",
                                onRetry = { retry() }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PokemonItem(pokemon: Pokemon) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val pokemonId = pokemon.url.split("/").dropLast(1).last()
            val imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$pokemonId.png"
            
            AsyncImage(
                model = imageUrl,
                contentDescription = pokemon.name,
                modifier = Modifier.size(100.dp)
            )
            
            Text(
                text = pokemon.name.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun LoadingItem() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorItem(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Error: $message",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }
}