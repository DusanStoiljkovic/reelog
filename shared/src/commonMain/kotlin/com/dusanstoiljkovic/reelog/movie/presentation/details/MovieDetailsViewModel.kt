package com.dusanstoiljkovic.reelog.movie.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.dusanstoiljkovic.reelog.core.domain.Result
import com.dusanstoiljkovic.reelog.core.presentation.navigation.Route
import com.dusanstoiljkovic.reelog.movie.data.mappers.toMovie
import com.dusanstoiljkovic.reelog.movie.domain.DiaryEntry
import com.dusanstoiljkovic.reelog.movie.domain.DiaryRepository
import com.dusanstoiljkovic.reelog.movie.domain.MovieRepository
import com.dusanstoiljkovic.reelog.movie.domain.WatchlistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MovieDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: MovieRepository,
    private val watchlistRepository: WatchlistRepository,
    private val diaryRepository: DiaryRepository
) : ViewModel() {

    private val movieId = savedStateHandle.toRoute<Route.MovieDetails>().movieId
    private val _state = MutableStateFlow(MovieDetailsUiState())
    val state = _state.asStateFlow()

    init {
        load()
        observeWatchlist()
        observeWatched()
    }

    private fun load() {
        viewModelScope.launch {

            when(val result = repository.getMovieDetails(movieId)) {
                is Result.Success -> { _state.update { it.copy(isLoading = false, movie = result.data, error = null) }}
                is Result.Error -> { _state.update { it.copy(isLoading = false, movie = null, error = result.error) }}
            }
        }
    }

    private fun observeWatchlist() {
        viewModelScope.launch {
            watchlistRepository.isInWatchlist(movieId).collect { saved ->
                _state.update { it.copy(isInWatchlist = saved) }
            }
        }
    }

    private fun observeWatched() {
        viewModelScope.launch {
            diaryRepository.isWatched(movieId).collect { saved ->
                _state.update { it.copy(isWatched = saved) }
            }
        }
    }

    fun onToggleWatchlist() {
        viewModelScope.launch {
            if(state.value.isInWatchlist) {
                watchlistRepository.remove(movieId)
            } else {
               state.value.movie?.let {movie ->
                   watchlistRepository.add(movie.toMovie())
               }
            }
        }
    }

    fun onMarkWatchedClick() {
        _state.update { it.copy(isWatchedSheetOpen = true) }
    }

    fun onDismissWatchedSheet() {
        _state.update { it.copy(isWatchedSheetOpen = false) }
    }

    fun onSaveDiaryEntry(rating: Double, note: String?, watchedAt: Long) {
        val movie = _state.value.movie ?: return
        val diaryEntry = DiaryEntry(
            movieId = movie.id,
            title = movie.title,
            posterUrl = movie.posterUrl,
            year = movie.year,
            rating = rating,
            note = note?.trim()?.takeIf { it.isNotEmpty() },
            watchedAt = watchedAt,
            runtimeMinutes = movie.runtimeMinutes,
            genres = movie.genres
        )

        _state.update { it.copy(isWatchedSheetOpen = false) }

        viewModelScope.launch {
            diaryRepository.add(diaryEntry)
            if(state.value.isInWatchlist) {
                watchlistRepository.remove(movie.id)
            }
        }
    }
}