package com.example.footballlc

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

fun String.toFormattedDate(): String {
    return try {
        val parsedDate = LocalDate.parse(this, DateTimeFormatter.ofPattern("yyyy-MM-dd"))
        parsedDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))
    } catch (e: Exception) {
        ""
    }
}

fun String.toFormattedTime(): String {
    return try {
        val parsedTime = LocalTime.parse(this, DateTimeFormatter.ofPattern("HH:mm"))
        parsedTime.format(DateTimeFormatter.ofPattern("HH:mm"))
    } catch (e: Exception) {
        ""
    }
}
