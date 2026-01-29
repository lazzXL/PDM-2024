package pt.isel.http.dto.response

import kotlinx.serialization.Serializable
import pt.isel.domain.Message
import java.time.LocalDateTime

@Serializable
data class MessageResponseDto(
    val id: UInt,
    val content: String,
    val date: String,
    val sender: UInt
) {
   fun toMessage() = Message(id, content, LocalDateTime.parse(date), sender)
}