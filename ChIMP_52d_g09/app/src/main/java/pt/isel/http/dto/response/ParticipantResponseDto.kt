package pt.isel.http.dto.response

import kotlinx.serialization.Serializable
import pt.isel.domain.Participant
import pt.isel.domain.Permission

@Serializable
data class ParticipantResponseDto(
    val id: UInt,
    val user: UserResponseDto,
    val channel: ChannelResponseDto,
    val permission: Permission
)
{
    fun toParticipant() = Participant(id, user.toUser(), channel.toChannel(), permission)
}