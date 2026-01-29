package pt.isel.channel

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

fun formatFriendlyTimestamp(timestamp: LocalDateTime): String {
    val now = LocalDateTime.now()
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    val daysDifference = ChronoUnit.DAYS.between(timestamp.toLocalDate(), now.toLocalDate()).toInt()

    return when (daysDifference) {
        0 -> "Today ${timestamp.format(timeFormatter)}"
        1 -> "Yesterday ${timestamp.format(timeFormatter)}"
        // Maybe add more in th future ??
        else -> {
            val dateFormatter = DateTimeFormatter.ofPattern("d MMM yyyy HH:mm")
            timestamp.format(dateFormatter)
        }
    }
}