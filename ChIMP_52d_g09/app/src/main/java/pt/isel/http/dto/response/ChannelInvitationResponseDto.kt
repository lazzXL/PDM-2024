package pt.isel.http.dto.response

import kotlinx.serialization.Serializable
import pt.isel.domain.*
import java.util.UUID

@Serializable
data class ChannelInvitationResponseDto(
    val id: UInt,
    val code: String,
    val channel: ChannelResponseDto,
    val permission: Permission

) {
   fun toChannelInvitation() = ChannelInvitation(id, UUID.fromString(code), channel.toChannel(), permission)
}