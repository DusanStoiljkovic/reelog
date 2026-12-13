package com.dusanstoiljkovic.reelog.movie.presentation.discover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dusanstoiljkovic.reelog.movie.domain.MovieRepository
import com.dusanstoiljkovic.reelog.movie.domain.WatchlistRepository
import com.dusanstoiljkovic.reelog.core.domain.Result
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DiscoverViewModel(
    private val movieRepo: MovieRepository,
    private val watchRepo: WatchlistRepository
) : ViewModel() {
    private val _state = MutableStateFlow(DiscoverUiState())
    val state = _state.asStateFlow()

    init {
        load()
        observeWatchlist()
    }

    fun load() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            val trendingCall = async { movieRepo.getTrending() }
            val nowPlayingCall = async { movieRepo.getNowPlaying() }

            val trending = trendingCall.await()
            val nowPlaying = nowPlayingCall.await()

            val trendingList = (trending as? Result.Success)?.data.orEmpty()
            val nowPlayingList = (nowPlaying as? Result.Success)?.data.orEmpty()

            val error = if(trending is Result.Error && nowPlaying is Result.Error) trending.error else null

            _state.update { it.copy(trending = trendingList, nowPlaying = nowPlayingList, isLoading = false, error = error) }
        }
    }

    private fun observeWatchlist() {
        viewModelScope.launch {
            watchRepo.getWatchlist().collect { movies -> _state.update { it.copy(upNext = movies.lastOrNull()) } }
        }
    }

    fun onRetry() {
       load()
    }
}