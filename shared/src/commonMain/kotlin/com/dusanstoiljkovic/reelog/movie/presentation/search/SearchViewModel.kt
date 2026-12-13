package com.dusanstoiljkovic.reelog.movie.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dusanstoiljkovic.reelog.core.domain.Result
import com.dusanstoiljkovic.reelog.movie.domain.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import reelog.shared.generated.resources.Res

class SearchViewModel(
    private val movieRepository: MovieRepository
) : ViewModel() {
    private val _state = MutableStateFlow(SearchUiState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.map { it.query.trim() }
                .distinctUntilChanged()
                .debounce(500)
                .collectLatest { query ->
                    if(query.isBlank()) {
                        _state.update { SearchUiState() }
                    } else {
                        search(query)
                    }
                }
        }
    }

    fun onQueryChange(query: String) {
        _state.update { it.copy(query = query)}
    }

    fun onSearch() {
        val query = _state.value.query.trim()
        if(query.isBlank()) return

        viewModelScope.launch { search(query) }
    }

    private suspend fun search(query: String) {
        _state.update { it.copy(isLoading = true, error = null) }
        
        when(val result = movieRepository.searchMovies(query)) {
            is Result.Success -> {
                _state.update { it.copy(isLoading = false, movies = result.data, hasSearched = true) }
            }
            is Result.Error -> {
                _state.update { it.copy(isLoading = false, error = result.error, hasSearched = true) }
            }
        }
    }

    fun onRetry() {}
}