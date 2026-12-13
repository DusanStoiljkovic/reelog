package com.dusanstoiljkovic.reelog.movie.presentation.watchlist

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dusanstoiljkovic.reelog.movie.domain.WatchlistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.update

class WatchlistViewModel(
    private val watchlistRepository: WatchlistRepository
) : ViewModel() {

    private val _state = MutableStateFlow(WatchlistUiState())
    val state = _state.asStateFlow()

    init {
        loadWatchlist()
    }

    private fun loadWatchlist() {
        viewModelScope.launch {
            watchlistRepository.getWatchlist().collect { movies ->
                _state.update { it.copy(movies = movies, isLoading = false) }
            }
        }
    }

    fun onRemove(id: Int) {
        viewModelScope.launch {
            watchlistRepository.remove(id)
        }
    }
}