package pt.isel.domain

import java.util.UUID

data class RegisterInvitation (
    val id: UInt,
    val code: UUID,
)
