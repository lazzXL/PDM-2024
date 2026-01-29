package pt.isel.http.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class JoinPublicChannelDto (
    val channelId: UInt
)