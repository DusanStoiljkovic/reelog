package com.dusanstoiljkovic.reelog.core.presentation

import kotlinx.datetime.LocalDate

private val shortMonths = listOf(
    "Jan", "Feb", "Mar", "Apr", "May", "Jun",
    "Jul", "Aug", "Sep", "Oct", "Nov", "Dec",
)

fun LocalDate.formatShort(): String = "$day ${shortMonths[month.ordinal]} $year"

fun LocalDate.formatDayMonth(): String = "$day ${shortMonths[month.ordinal]}"
