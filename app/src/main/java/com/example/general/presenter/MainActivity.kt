package com.example.general.presenter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.lifecycle.ViewModelProvider
import com.example.general.data.PokemonRepositoryImpl
import com.example.general.data.RetrofitInstance
import com.example.general.domain.FetchPokemonUseCase
import com.example.general.ui.theme.GeneralTheme

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: PokemonViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val apiService = RetrofitInstance.apiService
        val repo = PokemonRepositoryImpl(apiService)
        val useCase = FetchPokemonUseCase(repo)
        val factory = GenericViewModelFactory(PokemonViewModel::class.java) {
            PokemonViewModel(useCase)
        }
        viewModel = ViewModelProvider(this, factory)[PokemonViewModel::class.java]
        enableEdgeToEdge()
//        For testing only
        viewModel.fetchPokemon()
        setContent {
            GeneralTheme {
                Text("scam")
            }
        }
    }
}