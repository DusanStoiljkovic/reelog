package com.dusanstoiljkovic.reelog.movie.presentation.watchlist

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.dusanstoiljkovic.reelog.core.presentation.components.PillButton
import com.dusanstoiljkovic.reelog.core.presentation.components.ReelogIconButton
import com.dusanstoiljkovic.reelog.core.presentation.components.ScreenHeader
import com.dusanstoiljkovic.reelog.movie.domain.Movie
import com.dusanstoiljkovic.reelog.movie.presentation.components.StateMessage
import com.dusanstoiljkovic.reelog.movie.presentation.diary.DiaryList
import com.dusanstoiljkovic.reelog.movie.presentation.diary.DiaryUiState
import com.dusanstoiljkovic.reelog.movie.presentation.diary.DiaryViewModel
import org.jetbrains.compose.resources.painterResource
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_bookmark_add
import reelog.shared.generated.resources.ic_check
import reelog.shared.generated.resources.ic_eye
import reelog.shared.generated.resources.ic_search

@Composable
fun MyMoviesScreenRoot(
    watchlistViewModel: WatchlistViewModel,
    diaryViewModel: DiaryViewModel,
    onMovieClick: (Int) -> Unit,
    onSearchClick: () -> Unit,
) {
    val state by watchlistViewModel.state.collectAsStateWithLifecycle()
    val diaryState by diaryViewModel.state.collectAsStateWithLifecycle()
    MyMoviesScreen(
        state = state,
        diaryState = diaryState,
        onMovieClick = onMovieClick,
        onSearchClick = onSearchClick,
        onSortChange = watchlistViewModel::onSortChange,
        onDeleteDiaryEntry = diaryViewModel::onDelete,
    )
}

@Composable
fun MyMoviesScreen(
    state: WatchlistUiState,
    diaryState: DiaryUiState,
    onMovieClick: (Int) -> Unit,
    onSearchClick: () -> Unit,
    onSortChange: (WatchlistSort) -> Unit,
    onDeleteDiaryEntry: (Long) -> Unit,
) {
    // Which inner tab is open is pure UI state, so it lives here, not in the ViewModel.
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    Column(Modifier.fillMaxSize()) {
        ScreenHeader(
            title = "My Movies",
            actions = {
                ReelogIconButton(
                    icon = Res.drawable.ic_search,
                    contentDescription = "Search movies",
                    onClick = onSearchClick,
                )
            },
        )

        MyMoviesTabs(
            selectedTab = selectedTab,
            watchlistCount = state.movies.size,
            watchedCount = diaryState.entries.size,
            onTabSelected = { selectedTab = it },
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            when {
                selectedTab == 1 -> WatchedTab(
                    state = diaryState,
                    onMovieClick = onMovieClick,
                    onDelete = onDeleteDiaryEntry,
                )

                state.isLoading -> CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.Center),
                )

                state.movies.isEmpty() -> StateMessage(
                    illustration = { EmptyWatchlistIllustration() },
                    title = "Your watchlist is empty",
                    description = "Save films you want to see and they’ll wait for you here, even offline.",
                    action = {
                        PillButton(
                            text = "Search films",
                            icon = Res.drawable.ic_search,
                            onClick = onSearchClick,
                        )
                    },
                )

                else -> WatchlistGrid(
                    movies = state.sortedMovies,
                    sort = state.sort,
                    onSortChange = onSortChange,
                    onMovieClick = onMovieClick,
                )
            }
        }
    }
}

@Composable
private fun WatchedTab(
    state: DiaryUiState,
    onMovieClick: (Int) -> Unit,
    onDelete: (Long) -> Unit,
) {
    when {
        state.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }

        state.entries.isEmpty() -> StateMessage(
            icon = Res.drawable.ic_eye,
            title = "Nothing watched yet",
            description = "Open a film and tap “Mark as watched” to log it here with your rating.",
        )

        else -> DiaryList(
            entries = state.entries,
            onMovieClick = onMovieClick,
            onDelete = onDelete,
        )
    }
}

@Composable
private fun MyMoviesTabs(
    selectedTab: Int,
    watchlistCount: Int,
    watchedCount: Int,
    onTabSelected: (Int) -> Unit,
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
        ) {
            listOf("Watchlist" to watchlistCount, "Watched" to watchedCount)
                .forEachIndexed { index, (label, count) ->
                    MyMoviesTab(
                        label = label,
                        count = count,
                        selected = index == selectedTab,
                        onClick = { onTabSelected(index) },
                        modifier = Modifier.weight(1f),
                    )
                }
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    }
}

@Composable
private fun MyMoviesTab(
    label: String,
    count: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = modifier
            .fillMaxHeight()
            .selectable(selected = selected, onClick = onClick, role = Role.Tab),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                ),
                color = if (selected) colors.onSurface else colors.onSurfaceVariant,
            )
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (selected) colors.primaryContainer else colors.surfaceVariant)
                    .padding(horizontal = 6.dp, vertical = 1.dp),
            )
        }
        if (selected) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 40.dp)
                    .height(3.dp)
                    .clip(RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                    .background(colors.primary),
            )
        }
    }
}

@Composable
private fun WatchlistGrid(
    movies: List<Movie>,
    sort: WatchlistSort,
    onSortChange: (WatchlistSort) -> Unit,
    onMovieClick: (Int) -> Unit,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier.padding(start = 4.dp, top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = if (movies.size == 1) "1 film" else "${movies.size} films",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Normal),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                )
                SortChip(
                    label = "Date added",
                    selected = sort == WatchlistSort.DateAdded,
                    onClick = { onSortChange(WatchlistSort.DateAdded) },
                )
                Spacer(Modifier.size(8.dp))
                SortChip(
                    label = "Release year",
                    selected = sort == WatchlistSort.ReleaseYear,
                    onClick = { onSortChange(WatchlistSort.ReleaseYear) },
                )
            }
        }
        items(movies, key = { it.id }) { movie ->
            PosterCard(movie = movie, onClick = { onMovieClick(movie.id) })
        }
    }
}

@Composable
private fun SortChip(label: String, selected: Boolean, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(8.dp)
    // 48 dp tall touch target, 32 dp visible chip
    Box(
        modifier = Modifier
            .height(48.dp)
            .selectable(selected = selected, onClick = onClick, role = Role.RadioButton),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier
                .height(32.dp)
                .clip(shape)
                .then(
                    if (selected) Modifier.background(colors.primaryContainer)
                    else Modifier.border(1.dp, colors.outline, shape)
                )
                .padding(start = if (selected) 8.dp else 16.dp, end = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (selected) {
                Icon(
                    painter = painterResource(Res.drawable.ic_check),
                    contentDescription = null,
                    tint = colors.onPrimaryContainer,
                    modifier = Modifier.size(18.dp),
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                ),
                color = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun PosterCard(movie: Movie, onClick: () -> Unit) {
    Column(
        modifier = Modifier.clickable(onClick = onClick),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        AsyncImage(
            model = movie.posterUrl,
            contentDescription = "Poster: ${movie.title}",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(111f / 166f)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
        )
        Column {
            Text(
                text = movie.title,
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp, lineHeight = 18.sp),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = movie.year?.toString() ?: "—",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Normal),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** Two tilted grey cards with a dashed pink card in front, as in the design. */
@Composable
private fun EmptyWatchlistIllustration() {
    val colors = MaterialTheme.colorScheme
    val cardShape = RoundedCornerShape(8.dp)
    Box(Modifier.size(width = 150.dp, height = 120.dp)) {
        Box(
            Modifier
                .offset(x = 8.dp, y = 18.dp)
                .size(64.dp, 96.dp)
                .rotate(-9f)
                .background(colors.surfaceVariant, cardShape),
        )
        Box(
            Modifier
                .offset(x = 78.dp, y = 18.dp)
                .size(64.dp, 96.dp)
                .rotate(9f)
                .background(colors.surfaceVariant, cardShape),
        )
        Box(
            modifier = Modifier
                .offset(x = 43.dp, y = 4.dp)
                .size(64.dp, 96.dp)
                .background(colors.background, cardShape)
                .drawBehind {
                    drawRoundRect(
                        color = colors.primary,
                        cornerRadius = CornerRadius(8.dp.toPx()),
                        style = Stroke(
                            width = 2.dp.toPx(),
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)),
                        ),
                    )
                },
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(Res.drawable.ic_bookmark_add),
                contentDescription = null,
                tint = colors.primary,
                modifier = Modifier.size(28.dp),
            )
        }
    }
}
