package com.houdin.genres.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.houdin.common.state.UiState
import com.houdin.domain.model.Genre
import com.houdin.domain.repository.IGenreRepository
import com.houdin.domain.result.DomainResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GenresViewModel @Inject constructor(
    private val repository: IGenreRepository
) : ViewModel() {

    private val _genres = MutableStateFlow<UiState<List<Genre>>>(UiState.Loading)
    val genres = _genres.asStateFlow()

    init {
        getAllGenres()
    }

    private fun getAllGenres() {
        viewModelScope.launch {
            repository.getAllGenres().collect {
                _genres.value = when(it) {
                    is DomainResult.Loading -> UiState.Loading
                    is DomainResult.Success -> UiState.Success(data = it.data)
                    is DomainResult.Error -> UiState.Error(message = it.error.toString())
                }
            }
        }
    }
}