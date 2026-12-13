package com.dusanstoiljkovic.reelog.movie.presentation.details

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.dusanstoiljkovic.reelog.core.presentation.components.PillButton
import com.dusanstoiljkovic.reelog.core.presentation.components.PillStyle
import com.dusanstoiljkovic.reelog.core.presentation.components.RatingLabel
import com.dusanstoiljkovic.reelog.core.presentation.components.ReelogIconButton
import com.dusanstoiljkovic.reelog.core.presentation.theme.ReelogColors
import com.dusanstoiljkovic.reelog.core.presentation.toMessage
import com.dusanstoiljkovic.reelog.movie.domain.MovieDetails
import com.dusanstoiljkovic.reelog.movie.presentation.components.StateMessage
import io.ktor.http.encodeURLQueryComponent
import org.jetbrains.compose.resources.painterResource
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_arrow_back
import reelog.shared.generated.resources.ic_bookmark_add
import reelog.shared.generated.resources.ic_check
import reelog.shared.generated.resources.ic_chevron_down
import reelog.shared.generated.resources.ic_external
import reelog.shared.generated.resources.ic_eye
import reelog.shared.generated.resources.ic_offline
import reelog.shared.generated.resources.ic_play

private val BackdropHeight = 219.dp
private val PosterOverlap = 84.dp

@Composable
fun MovieDetailsScreenRoot(
    viewModel: MovieDetailsViewModel,
    onBack: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    MovieDetailsScreen(
        state = state,
        onBack = onBack,
        onToggleWatchlist = viewModel::onToggleWatchlist,
        onMarkWatched = viewModel::onMarkWatchedClick,
        onDismissWatchedSheet = viewModel::onDismissWatchedSheet,
        onSaveDiaryEntry = viewModel::onSaveDiaryEntry,
    )
}

@Composable
fun MovieDetailsScreen(
    state: MovieDetailsUiState,
    onBack: () -> Unit,
    onToggleWatchlist: () -> Unit,
    onMarkWatched: () -> Unit,
    onDismissWatchedSheet: () -> Unit,
    onSaveDiaryEntry: (rating: Double, note: String?, watchedAt: Long) -> Unit,
) {
    when {
        state.isLoading -> Box(Modifier.fillMaxSize()) {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.Center),
            )
            TopBackButton(onBack = onBack)
        }

        state.error != null -> Box(Modifier.fillMaxSize()) {
            StateMessage(
                icon = Res.drawable.ic_offline,
                iconContainerColor = MaterialTheme.colorScheme.errorContainer,
                iconTint = ReelogColors.OnErrorContainer,
                title = "Couldn’t load this film",
                description = state.error.toMessage(),
            )
            TopBackButton(onBack = onBack)
        }

        state.movie != null -> MovieDetailsContent(
            movie = state.movie,
            isInWatchlist = state.isInWatchlist,
            isWatched = state.isWatched,
            onBack = onBack,
            onToggleWatchlist = onToggleWatchlist,
            onMarkWatched = onMarkWatched,
        )
    }

    val movie = state.movie
    if (state.isWatchedSheetOpen && movie != null) {
        MarkWatchedSheet(
            movieTitle = movie.title,
            movieYear = movie.year,
            onDismiss = onDismissWatchedSheet,
            onSave = onSaveDiaryEntry,
        )
    }
}

@Composable
private fun TopBackButton(onBack: () -> Unit) {
    ReelogIconButton(
        icon = Res.drawable.ic_arrow_back,
        contentDescription = "Back",
        onClick = onBack,
        modifier = Modifier
            .statusBarsPadding()
            .padding(8.dp),
    )
}

@Composable
private fun MovieDetailsContent(
    movie: MovieDetails,
    isInWatchlist: Boolean,
    isWatched: Boolean,
    onBack: () -> Unit,
    onToggleWatchlist: () -> Unit,
    onMarkWatched: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .padding(bottom = 24.dp),
    ) {
        Hero(
            movie = movie,
            onBack = onBack,
            onOpenTmdb = { uriHandler.openUri("https://www.themoviedb.org/movie/${movie.id}") },
        )

        if (movie.genres.isNotEmpty()) {
            GenreChips(
                genres = movie.genres,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
            )
        }

        if (movie.overview.isNotBlank()) {
            ExpandableOverview(
                text = movie.overview,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
            )
        }

        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (isInWatchlist) {
                PillButton(
                    text = "In your watchlist",
                    style = PillStyle.Tonal,
                    icon = Res.drawable.ic_check,
                    onClick = onToggleWatchlist,
                    height = 52.dp,
                    modifier = Modifier.fillMaxWidth(),
                )
            } else {
                PillButton(
                    text = "Add to watchlist",
                    style = PillStyle.Primary,
                    icon = Res.drawable.ic_bookmark_add,
                    onClick = onToggleWatchlist,
                    height = 52.dp,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Already in the diary: same button, logs another viewing
                PillButton(
                    text = if (isWatched) "Log again" else "Mark as watched",
                    style = PillStyle.Secondary,
                    icon = if (isWatched) Res.drawable.ic_check else Res.drawable.ic_eye,
                    onClick = onMarkWatched,
                    modifier = Modifier.weight(1f),
                )
                PillButton(
                    text = "Watch trailer",
                    style = PillStyle.Outlined,
                    icon = Res.drawable.ic_play,
                    trailingIcon = Res.drawable.ic_external,
                    onClick = {
                        val q = "${movie.title} ${movie.year ?: ""} official trailer".encodeURLQueryComponent()
                        uriHandler.openUri("https://www.youtube.com/results?search_query=$q")
                    },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun Hero(
    movie: MovieDetails,
    onBack: () -> Unit,
    onOpenTmdb: () -> Unit,
) {
    Box(Modifier.fillMaxWidth()) {
        AsyncImage(
            model = movie.backdropUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(BackdropHeight)
                .background(MaterialTheme.colorScheme.surfaceVariant),
        )

        // Round see-through buttons on top of the backdrop
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            ReelogIconButton(
                icon = Res.drawable.ic_arrow_back,
                contentDescription = "Back",
                onClick = onBack,
                tint = Color.White,
                containerColor = ReelogColors.Scrim,
            )
            ReelogIconButton(
                icon = Res.drawable.ic_external,
                contentDescription = "Open on TMDB",
                onClick = onOpenTmdb,
                tint = Color.White,
                containerColor = ReelogColors.Scrim,
            )
        }

        // Poster overlaps the backdrop by 84 dp; title sits next to it, below the backdrop
        Row(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = BackdropHeight - PosterOverlap),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AsyncImage(
                model = movie.posterUrl,
                contentDescription = "Poster: ${movie.title}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 112.dp, height = 168.dp)
                    .shadow(elevation = 12.dp, shape = RoundedCornerShape(10.dp))
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(top = PosterOverlap + 12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                val meta = listOfNotNull(
                    movie.year?.toString(),
                    movie.runtimeMinutes?.takeIf { it > 0 }?.let(::formatRuntime),
                ).joinToString(" · ")
                if (meta.isNotEmpty()) {
                    Text(
                        text = meta,
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 14.sp, lineHeight = 20.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                RatingLabel(
                    rating = movie.rating,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GenreChips(genres: List<String>, modifier: Modifier = Modifier) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        genres.forEach { genre ->
            Box(
                modifier = Modifier
                    .height(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = genre,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
private fun ExpandableOverview(text: String, modifier: Modifier = Modifier) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    var overflows by remember { mutableStateOf(false) }

    Column(modifier) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = if (expanded) Int.MAX_VALUE else 3,
            overflow = TextOverflow.Ellipsis,
            onTextLayout = { if (!expanded) overflows = it.hasVisualOverflow },
        )
        if (overflows || expanded) {
            TextButton(
                onClick = { expanded = !expanded },
                contentPadding = PaddingValues(horizontal = 0.dp),
                modifier = Modifier.height(40.dp),
            ) {
                Text(
                    text = if (expanded) "Show less" else "Show more",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.size(4.dp))
                Icon(
                    painter = painterResource(Res.drawable.ic_chevron_down),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .size(18.dp)
                        .rotate(if (expanded) 180f else 0f),
                )
            }
        }
    }
}

private fun formatRuntime(minutes: Int): String {
    val h = minutes / 60
    val m = minutes % 60
    return when {
        h == 0 -> "${m}m"
        m == 0 -> "${h}h"
        else -> "${h}h ${m}m"
    }
}
