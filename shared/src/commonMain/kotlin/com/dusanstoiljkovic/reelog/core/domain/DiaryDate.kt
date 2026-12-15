package com.dusanstoiljkovic.reelog.core.domain

import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
fun todayAsUtcMillis(): Long =
    Clock.System.todayIn(TimeZone.currentSystemDefault())
        .atStartOfDayIn(TimeZone.UTC)
        .toEpochMilliseconds()

@OptIn(ExperimentalTime::class)
fun Long.toUtcDate(): LocalDate =
    Instant.fromEpochMilliseconds(this).toLocalDateTime(TimeZone.UTC).date