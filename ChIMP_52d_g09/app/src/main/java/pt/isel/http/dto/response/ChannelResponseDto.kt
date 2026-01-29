package pt.isel.http.dto.response

import kotlinx.serialization.Serializable
import pt.isel.domain.Channel
import pt.isel.domain.Visibility

@Serializable
data class ChannelResponseDto(
    val id: UInt,
    val name: String,
    val adminID: UInt,
    val description: String,
    val visibility: Visibility

) {
    fun toChannel() = Channel(id, name, description, adminID, visibility)
}