package com.dusanstoiljkovic.reelog.movie.presentation.details

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.dusanstoiljkovic.reelog.core.presentation.components.PillButton
import com.dusanstoiljkovic.reelog.core.presentation.components.PillStyle
import com.dusanstoiljkovic.reelog.core.presentation.formatShort
import com.dusanstoiljkovic.reelog.core.presentation.theme.ReelogColors
import com.dusanstoiljkovic.reelog.core.presentation.toUtcDate
import com.dusanstoiljkovic.reelog.core.presentation.todayAsUtcMillis
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_calendar
import reelog.shared.generated.resources.ic_chevron_down
import reelog.shared.generated.resources.ic_star
import reelog.shared.generated.resources.ic_star_outline

private const val NOTE_LIMIT = 140

/**
 * "Mark as watched" sheet from the design: date, rating (half stars) and an optional note.
 * What the user types here is a draft and stays in this composable; the ViewModel only
 * gets the final values through [onSave].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarkWatchedSheet(
    movieTitle: String,
    movieYear: Int?,
    onDismiss: () -> Unit,
    onSave: (rating: Double, note: String?, watchedAt: Long) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    var rating by rememberSaveable { mutableDoubleStateOf(0.0) }
    var note by rememberSaveable { mutableStateOf("") }
    var watchedAt by rememberSaveable { mutableLongStateOf(todayAsUtcMillis()) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }

    // Slide the sheet down first, then tell the ViewModel it is closed.
    fun closeThen(action: () -> Unit) {
        scope.launch { sheetState.hide() }.invokeOnCompletion { action() }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(start = 24.dp, end = 24.dp, bottom = 24.dp),
        ) {
            Text(
                text = "Mark as watched",
                style = MaterialTheme.typography.headlineSmall,
            )
            Text(
                text = listOfNotNull(movieTitle, movieYear?.toString()).joinToString(" · "),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp),
            )

            Spacer(Modifier.height(24.dp))
            FieldLabel("Date watched")
            DateField(millis = watchedAt, onClick = { showDatePicker = true })

            Spacer(Modifier.height(24.dp))
            FieldLabel("Your rating")
            Row(verticalAlignment = Alignment.CenterVertically) {
                StarRatingInput(rating = rating, onRatingChange = { rating = it })
                Spacer(Modifier.size(12.dp))
                Text(
                    text = if (rating > 0) "${formatRating(rating)} / 5" else "Tap to rate",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (rating > 0) MaterialTheme.colorScheme.onSurface
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(Modifier.height(24.dp))
            FieldLabel("Note (optional)")
            OutlinedTextField(
                value = note,
                onValueChange = { if (it.length <= NOTE_LIMIT) note = it },
                placeholder = { Text("What stayed with you?") },
                minLines = 3,
                maxLines = 5,
                shape = RoundedCornerShape(12.dp),
                textStyle = MaterialTheme.typography.bodyLarge,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    cursorColor = MaterialTheme.colorScheme.primary,
                    focusedPlaceholderColor = MaterialTheme.colorScheme.outline,
                    unfocusedPlaceholderColor = MaterialTheme.colorScheme.outline,
                ),
                supportingText = {
                    Text(
                        text = "${note.length} / $NOTE_LIMIT",
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth(),
                    )
                },
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                PillButton(
                    text = "Cancel",
                    style = PillStyle.Outlined,
                    onClick = { closeThen(onDismiss) },
                    modifier = Modifier.weight(1f),
                )
                PillButton(
                    text = "Save",
                    style = PillStyle.Primary,
                    enabled = rating > 0,
                    onClick = { closeThen { onSave(rating, note, watchedAt) } },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }

    if (showDatePicker) {
        WatchedDatePicker(
            initialMillis = watchedAt,
            onConfirm = {
                watchedAt = it
                showDatePicker = false
            },
            onDismiss = { showDatePicker = false },
        )
    }
}

@Composable
private fun FieldLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(bottom = 8.dp),
    )
}

@Composable
private fun DateField(millis: Long, onClick: () -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    val isToday = millis == todayAsUtcMillis()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(shape)
            .border(1.dp, MaterialTheme.colorScheme.outline, shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(Res.drawable.ic_calendar),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp),
        )
        Text(
            text = (if (isToday) "Today · " else "") + millis.toUtcDate().formatShort(),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f),
        )
        Icon(
            painter = painterResource(Res.drawable.ic_chevron_down),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp),
        )
    }
}

/** Five stars; tapping the left half of a star gives a half point. */
@Composable
private fun StarRatingInput(rating: Double, onRatingChange: (Double) -> Unit) {
    val currentOnChange by rememberUpdatedState(onRatingChange)
    Row(
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        modifier = Modifier.semantics {
            contentDescription = if (rating > 0) "Rating ${formatRating(rating)} of 5" else "Not rated"
        },
    ) {
        for (star in 1..5) {
            val fill = when {
                rating >= star -> 1f
                rating >= star - 0.5 -> 0.5f
                else -> 0f
            }
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .pointerInput(star) {
                        detectTapGestures { offset ->
                            val leftHalf = offset.x < size.width / 2f
                            currentOnChange(if (leftHalf) star - 0.5 else star.toDouble())
                        }
                    },
                contentAlignment = Alignment.Center,
            ) {
                Star(fill = fill)
            }
        }
    }
}

@Composable
private fun Star(fill: Float) {
    Box(Modifier.size(34.dp)) {
        if (fill < 1f) {
            Icon(
                painter = painterResource(Res.drawable.ic_star_outline),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.outline,
                modifier = Modifier.fillMaxSize(),
            )
        }
        if (fill > 0f) {
            // Clip a full yellow star to the filled part (half or whole)
            Box(
                Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(fill)
                    .clipToBounds(),
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_star),
                    contentDescription = null,
                    tint = ReelogColors.Star,
                    modifier = Modifier
                        .wrapContentWidth(align = Alignment.Start, unbounded = true)
                        .size(34.dp),
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun WatchedDatePicker(
    initialMillis: Long,
    onConfirm: (Long) -> Unit,
    onDismiss: () -> Unit,
) {
    val today = remember { todayAsUtcMillis() }
    val state = rememberDatePickerState(
        initialSelectedDateMillis = initialMillis,
        // You can't have watched a film tomorrow
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean = utcTimeMillis <= today
        },
    )
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                val selected = state.selectedDateMillis
                if (selected != null) onConfirm(selected) else onDismiss()
            }) {
                Text("OK", fontWeight = FontWeight.SemiBold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    ) {
        DatePicker(state = state)
    }
}

/** 4 → "4", 4.5 → "4.5" */
fun formatRating(rating: Double): String =
    if (rating % 1.0 == 0.0) rating.toInt().toString() else rating.toString()
