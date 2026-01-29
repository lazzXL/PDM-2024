package pt.isel.http.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateMessageDto(
    val content: String,
    val channelId: UInt,
)