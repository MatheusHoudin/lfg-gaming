package com.houdin.genres.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.houdin.common.state.UiState
import com.houdin.genres.viewmodel.GenresViewModel

@Composable
fun GenresPage() {
    val viewModel: GenresViewModel = viewModel<GenresViewModel>()
    val state by viewModel.genres.collectAsStateWithLifecycle()

    when (val currentStte = state) {
        is UiState.Loading -> {
            println("Loading")
        }
        is UiState.Success -> {
            println(currentStte.data)
        }
        is UiState.Error -> {
            println("Error")
        }
    }
}