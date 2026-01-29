package pt.isel.domain

import java.util.UUID

data class ChannelInvitation (
    val id: UInt,
    val code: UUID,
    val channel: Channel,
    val permission: Permission,
)
