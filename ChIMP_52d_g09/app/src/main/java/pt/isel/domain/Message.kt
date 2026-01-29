package pt.isel.domain

import java.time.LocalDateTime

data class Message (
    val id: UInt,
    val content: String,
    val date: LocalDateTime,
    val senderId: UInt,
)
