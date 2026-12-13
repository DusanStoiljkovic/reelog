package com.dusanstoiljkovic.reelog.movie.presentation.diary

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.dusanstoiljkovic.reelog.core.presentation.components.RatingStars
import com.dusanstoiljkovic.reelog.core.presentation.formatDayMonth
import com.dusanstoiljkovic.reelog.core.presentation.theme.ReelogColors
import com.dusanstoiljkovic.reelog.core.presentation.toUtcDate
import com.dusanstoiljkovic.reelog.movie.domain.DiaryEntry
import com.dusanstoiljkovic.reelog.movie.presentation.details.formatRating
import org.jetbrains.compose.resources.painterResource
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_trash

/**
 * Watched tab from the design: entries grouped by month ("DECEMBER 2026 · 2 films"),
 * newest first. Tap opens the film, long press offers to delete the entry.
 */
@Composable
fun DiaryList(
    entries: List<DiaryEntry>,
    onMovieClick: (Int) -> Unit,
    onDelete: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Entries already come newest first, and groupBy keeps that order.
    val months = remember(entries) {
        entries.groupBy { entry ->
            val date = entry.watchedAt.toUtcDate()
            "${date.month.name} ${date.year}"
        }
    }
    var entryToDelete by rememberSaveable { mutableStateOf<Long?>(null) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
    ) {
        months.forEach { (month, monthEntries) ->
            item(key = "header-$month") {
                MonthHeader(label = month, count = monthEntries.size)
            }
            items(monthEntries, key = { it.id }) { entry ->
                DiaryRow(
                    entry = entry,
                    onClick = { onMovieClick(entry.movieId) },
                    onLongClick = { entryToDelete = entry.id },
                )
            }
        }
    }

    entryToDelete?.let { id ->
        val title = entries.firstOrNull { it.id == id }?.title.orEmpty()
        AlertDialog(
            onDismissRequest = { entryToDelete = null },
            icon = {
                Icon(painterResource(Res.drawable.ic_trash), contentDescription = null)
            },
            title = { Text("Delete this entry?") },
            text = { Text("Your rating and note for “$title” on this date will be removed. The film stays on TMDB.") },
            confirmButton = {
                TextButton(onClick = {
                    onDelete(id)
                    entryToDelete = null
                }) {
                    Text("Delete", color = ReelogColors.OnErrorContainer, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { entryToDelete = null }) { Text("Cancel") }
            },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        )
    }
}

@Composable
private fun MonthHeader(label: String, count: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.6.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = if (count == 1) "1 film" else "$count films",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun DiaryRow(
    entry: DiaryEntry,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        AsyncImage(
            model = entry.posterUrl,
            contentDescription = "Poster: ${entry.title}",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 56.dp, height = 84.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(colors.surfaceVariant),
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            // Title with the year in small grey type after it
            Text(
                text = buildAnnotatedString {
                    append(entry.title)
                    entry.year?.let {
                        withStyle(
                            SpanStyle(
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Normal,
                                fontFamily = MaterialTheme.typography.bodySmall.fontFamily,
                                color = colors.onSurfaceVariant,
                            ),
                        ) { append("  $it") }
                    }
                },
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, lineHeight = 22.sp),
                color = colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RatingStars(rating = entry.rating)
                Text(
                    text = formatRating(entry.rating),
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                    color = colors.onSurface,
                )
                Text(text = "·", style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant)
                Text(
                    text = entry.watchedAt.toUtcDate().formatDayMonth(),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
            }
            entry.note?.let { note ->
                Text(
                    text = "“$note”",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Normal,
                        fontStyle = FontStyle.Italic,
                    ),
                    color = colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
