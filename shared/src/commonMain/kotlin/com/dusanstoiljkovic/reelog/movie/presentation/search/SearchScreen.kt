package com.dusanstoiljkovic.reelog.movie.presentation.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dusanstoiljkovic.reelog.core.domain.DataError
import com.dusanstoiljkovic.reelog.core.presentation.components.PillButton
import com.dusanstoiljkovic.reelog.core.presentation.components.PillStyle
import com.dusanstoiljkovic.reelog.core.presentation.components.ScreenHeader
import com.dusanstoiljkovic.reelog.core.presentation.theme.ReelogColors
import com.dusanstoiljkovic.reelog.core.presentation.toMessage
import com.dusanstoiljkovic.reelog.movie.domain.Movie
import com.dusanstoiljkovic.reelog.movie.presentation.components.MovieListItem
import com.dusanstoiljkovic.reelog.movie.presentation.components.SearchField
import com.dusanstoiljkovic.reelog.movie.presentation.components.StateMessage
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_chevron_right
import reelog.shared.generated.resources.ic_offline
import reelog.shared.generated.resources.ic_refresh
import reelog.shared.generated.resources.ic_search
import reelog.shared.generated.resources.ic_search_off

@Composable
fun SearchScreenRoot(
    viewModel: SearchViewModel,
    onMovieClick: (Int) -> Unit,
    onOpenMyMovies: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SearchScreen(
        query = state.query,
        movies = state.movies,
        isLoading = state.isLoading,
        hasSearched = state.hasSearched,
        error = state.error,
        onQueryChange = viewModel::onQueryChange,
        onRetry = viewModel::onRetry,
        onMovieClick = onMovieClick,
        onOpenMyMovies = onOpenMyMovies,
    )
}

@Composable
fun SearchScreen(
    query: String,
    movies: List<Movie>,
    isLoading: Boolean,
    hasSearched: Boolean,
    error: DataError?,
    onQueryChange: (String) -> Unit,
    onRetry: () -> Unit,
    onMovieClick: (Int) -> Unit,
    onOpenMyMovies: () -> Unit,
    onSearch: () -> Unit = {},
) {
    Column(Modifier.fillMaxSize()) {
        if (query.isEmpty()) {
            ScreenHeader(title = "Search")
        } else {
            Spacer(Modifier.windowInsetsTopHeight(WindowInsets.statusBars))
        }

        SearchField(
            query = query,
            onQueryChange = onQueryChange,
            onSearch = onSearch,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp),
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            when {
                isLoading -> CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.Center),
                )

                error != null -> SearchErrorState(
                    error = error,
                    onRetry = onRetry,
                    onOpenMyMovies = onOpenMyMovies,
                )

                query.isBlank() || !hasSearched -> StateMessage(
                    icon = Res.drawable.ic_search,
                    title = "Find a movie",
                    description = "Search TMDB by title, then save films to your watchlist.",
                )

                movies.isEmpty() -> StateMessage(
                    icon = Res.drawable.ic_search_off,
                    title = "No movies found",
                    description = "Nothing on TMDB matches “$query”. Check the spelling or try fewer words.",
                    action = {
                        Text(
                            text = "Tip: search by the original title, e.g. “Sen to Chihiro”.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    },
                )

                else -> SearchResults(
                    query = query,
                    movies = movies,
                    onMovieClick = onMovieClick,
                )
            }
        }
    }
}

@Composable
private fun SearchResults(
    query: String,
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit,
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Text(
                text = buildAnnotatedString {
                    append("Results for ")
                    withStyle(SpanStyle(color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.SemiBold)) {
                        append("“$query”")
                    }
                },
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Normal),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 20.dp, end = 16.dp, top = 16.dp, bottom = 4.dp),
            )
        }
        items(movies, key = { it.id }) { movie ->
            MovieListItem(
                movie = movie,
                onClick = { onMovieClick(movie.id) },
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}

@Composable
private fun SearchErrorState(
    error: DataError,
    onRetry: () -> Unit,
    onOpenMyMovies: () -> Unit,
) {
    StateMessage(
        icon = Res.drawable.ic_offline,
        iconContainerColor = MaterialTheme.colorScheme.errorContainer,
        iconTint = ReelogColors.OnErrorContainer,
        title = "Can’t reach TMDB",
        description = error.toMessage(),
        action = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                PillButton(
                    text = "Try again",
                    icon = Res.drawable.ic_refresh,
                    onClick = onRetry,
                )
                Spacer(Modifier.height(8.dp))
                PillButton(
                    text = "Open My Movies",
                    style = PillStyle.Text,
                    trailingIcon = Res.drawable.ic_chevron_right,
                    onClick = onOpenMyMovies,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Your watchlist is saved on this phone and works offline.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        },
    )
}
