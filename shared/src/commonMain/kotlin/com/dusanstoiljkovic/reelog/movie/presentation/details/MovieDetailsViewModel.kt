package com.dusanstoiljkovic.reelog.movie.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.dusanstoiljkovic.reelog.core.domain.Result
import com.dusanstoiljkovic.reelog.core.presentation.navigation.Route
import com.dusanstoiljkovic.reelog.movie.domain.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MovieDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: MovieRepository
) : ViewModel() {

    private val movieId = savedStateHandle.toRoute<Route.MovieDetails>().movieId

    private val _state = MutableStateFlow(MovieDetailsUiState())
    val state = _state.asStateFlow()

    init {
        load()
    }

    private fun load() {
        viewModelScope.launch {

            when(val result = repository.getMovieDetails(movieId)) {
                is Result.Success -> { _state.update { it.copy(isLoading = false, movie = result.data, error = null) }}
                is Result.Error -> { _state.update { it.copy(isLoading = false, movie = null, error = result.error) }}
            }
        }
    }
}