package com.dusanstoiljkovic.reelog.movie.presentation.discover

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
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
import com.dusanstoiljkovic.reelog.movie.domain.Movie
import com.dusanstoiljkovic.reelog.movie.presentation.components.StateMessage
import io.ktor.util.hex
import org.jetbrains.compose.resources.painterResource
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_chevron_right
import reelog.shared.generated.resources.ic_compass
import reelog.shared.generated.resources.ic_film
import reelog.shared.generated.resources.ic_info
import reelog.shared.generated.resources.ic_offline
import reelog.shared.generated.resources.ic_refresh
import reelog.shared.generated.resources.ic_search
import reelog.shared.generated.resources.ic_star
import kotlin.math.roundToInt

@Composable
fun DiscoverScreenRoot(
    viewModel: DiscoverViewModel,
    onMovieClick: (Int) -> Unit,
    onAboutClick: () -> Unit,
    onOpenMyMovies: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    DiscoverScreen(
        state = state,
        onMovieClick = onMovieClick,
        onAboutClick = onAboutClick,
        onOpenMyMovies = onOpenMyMovies,
        onRetry = viewModel::onRetry
    )
}

@Composable
fun DiscoverScreen(
    state: DiscoverUiState,
    onMovieClick: (Int) -> Unit,
    onAboutClick: () -> Unit,
    onRetry: () -> Unit,
    onOpenMyMovies: () -> Unit,
) {
    Column(Modifier.fillMaxSize()) {
        DiscoverHeader(onAboutClick = onAboutClick)

        when {
            state.isLoading -> DiscoverLoading()

            state.error != null -> StateMessage(
                icon = Res.drawable.ic_offline,
                iconContainerColor = MaterialTheme.colorScheme.errorContainer,
                iconTint = ReelogColors.OnErrorContainer,
                title = "Can't reach TMDB",
                description = state.error.toMessage(),
                action = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        PillButton(text = "Try again", icon = Res.drawable.ic_refresh, onClick = onRetry)
                        Spacer(Modifier.height(8.dp))
                        PillButton(
                            text = "Open My Movies",
                            style = PillStyle.Text,
                            trailingIcon = Res.drawable.ic_chevron_right,
                            onClick = onOpenMyMovies,
                        )
                    }
                }
            )

            else -> DiscoverContent(state = state, onMovieClick = onMovieClick)
        }
    }
}

@Composable
fun DiscoverHeader(onAboutClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(64.dp)
            .padding(start = 20.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppMark(size = 30, radius = 9, iconSize = 18)
            Text(
                text = "Reelog",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontSize = 26.sp,
                    lineHeight = 32.sp,
                    letterSpacing = (-0.4).sp,
                    fontWeight = FontWeight.ExtraBold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        ReelogIconButton(
            icon = Res.drawable.ic_info,
            contentDescription = "About and credits",
            onClick = onAboutClick,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun DiscoverContent(
    state: DiscoverUiState,
    onMovieClick: (Int) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        if(state.trending.isNotEmpty()) {
            item { SectionTitle("Trending this week")}
            item {
                LazyRow(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(state.trending, key = { it.id }) { movie ->
                        PosterTile(movie = movie, onClick = { onMovieClick(movie.id)})
                    }
                }
            }
        }

        if(state.nowPlaying.isNotEmpty()) {
            item { Spacer(Modifier.height(12.dp))}
            item { SectionTitle("Now in cinemas")}
            item {
                LazyRow(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.nowPlaying, key = { it.id }) { movie ->
                        StillTile(movie = movie, onClick = { onMovieClick(movie.id)})
                    }
                }
            }
        }

        state.upNext?.let { movie ->
            item { Spacer(Modifier.height(12.dp))}
            item { SectionTitle("Up next from your watchlist")}
            item { UpNextCard(movie = movie, onClick = { onMovieClick(movie.id)})}
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .padding(start = 16.dp, end = 4.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun PosterTile(movie: Movie, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(112.dp)
            .clickable(onClick = onClick),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        AsyncImage(
            model = movie.posterUrl,
            contentDescription = "Poster: ${movie.title}",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 112.dp, height = 168.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        )
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = movie.title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            YearAndStar(movie)
        }
    }
}

@Composable
private fun StillTile(movie: Movie, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(208.dp)
            .clickable(onClick = onClick),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        AsyncImage(
            model = movie.backdropUrl ?: movie.posterUrl,
            contentDescription = "Still from ${movie.title}",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 208.dp, height = 117.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = movie.title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            movie.year?.let {
                Text(
                    text = it.toString(),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Normal),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}


@Composable
fun YearAndStar(movie: Movie) {
    val small = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Normal)
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = movie.year?.toString() ?: "-",
            style = small,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if(movie.rating > 0.0) {
            Text(text = "·", style = small, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Icon(
                painter = painterResource(Res.drawable.ic_star),
                contentDescription = null,
                tint = ReelogColors.Star,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = ((movie.rating * 10).roundToInt() / 10.0).toString(),
                style = small.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun UpNextCard(movie: Movie, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AsyncImage(
            model = movie.posterUrl,
            contentDescription = "Poster: ${movie.title}",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 76.dp, height = 114.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = movie.title,
                style = MaterialTheme.typography.titleLarge.copy(lineHeight = 26.sp),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            movie.year?.let {
                Text(
                    text = it.toString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            RatingLabel(rating = movie.rating)
            Spacer(Modifier.height(10.dp))
            PillButton(
                text = "Open details",
                style = PillStyle.Secondary,
                trailingIcon = Res.drawable.ic_chevron_right,
                onClick = onClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun DiscoverLoading() {
    val strong = MaterialTheme.colorScheme.surfaceVariant
    val soft = MaterialTheme.colorScheme.surfaceContainerHigh

    Column(Modifier.fillMaxSize()) {
        repeat(2) { section ->
            if (section > 0) Spacer(Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .height(48.dp)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart,
            ) {
                Block(width = 170.dp, height = 18.dp, color = strong)
            }
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState(), enabled = false)
                    .padding(start = 16.dp, end = 16.dp, top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                val tileWidth = if (section == 0) 112.dp else 208.dp
                val imageHeight = if (section == 0) 168.dp else 117.dp
                repeat(4) {
                    Column(
                        modifier = Modifier.width(tileWidth),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Block(width = tileWidth, height = imageHeight, color = strong, radius = if (section == 0) 8.dp else 12.dp)
                        Block(width = tileWidth * 0.9f, height = 12.dp, color = strong)
                        Block(width = tileWidth * 0.55f, height = 10.dp, color = soft)
                    }
                }
            }
        }
    }
}

@Composable
private fun Block(width: Dp, height: Dp, color: Color, radius: Dp = height / 2) {
    Box(
        Modifier
            .size(width = width, height = height)
            .background(color, RoundedCornerShape(radius)),
    )
}

@Composable
fun AppMark(size: Int, radius: Int, iconSize: Int) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(radius.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(Res.drawable.ic_film),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.size(iconSize.dp),
        )
    }
}
