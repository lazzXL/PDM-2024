package pt.isel.http.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class JoinChannelByInviteDto (
    val code: String
)