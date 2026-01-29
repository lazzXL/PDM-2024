package pt.isel.http.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class ChannelInvitationDto (
    val channelID : UInt,
    val permission : String

)