package com.dusanstoiljkovic.reelog.core.presentation

import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

/*
 * Diary dates are stored as midnight UTC of the chosen day, because that is
 * what the Material DatePicker returns. Reading them back with UTC gives the
 * same calendar day on every phone, whatever its time zone.
 */

/** Today (in the phone's time zone) as midnight UTC, in milliseconds. */
@OptIn(ExperimentalTime::class)
fun todayAsUtcMillis(): Long =
    Clock.System.todayIn(TimeZone.currentSystemDefault())
        .atStartOfDayIn(TimeZone.UTC)
        .toEpochMilliseconds()

/** Calendar day of a stored diary date. */
@OptIn(ExperimentalTime::class)
fun Long.toUtcDate(): LocalDate =
    Instant.fromEpochMilliseconds(this).toLocalDateTime(TimeZone.UTC).date

private val shortMonths = listOf(
    "Jan", "Feb", "Mar", "Apr", "May", "Jun",
    "Jul", "Aug", "Sep", "Oct", "Nov", "Dec",
)

/** 13 Dec 2026 */
fun LocalDate.formatShort(): String = "$day ${shortMonths[month.ordinal]} $year"

/** 6 Dec */
fun LocalDate.formatDayMonth(): String = "$day ${shortMonths[month.ordinal]}"
