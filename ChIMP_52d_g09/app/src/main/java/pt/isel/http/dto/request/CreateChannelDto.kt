package pt.isel.http.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateChannelDto(
    val name: String,
    val description: String,
    val isPublic: Boolean,
)