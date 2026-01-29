package pt.isel.http.dto.response

import kotlinx.serialization.Serializable
import pt.isel.domain.RegisterInvitation
import java.util.UUID

@Serializable
data class RegisterInvitationResponseDto(
    val id: String,
    val code: String
) {
   fun toRegisterInvitation() = RegisterInvitation(id.toUInt(), UUID.fromString(code))
}