package pt.isel.http.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class RegisterDto(
    val invitation: String,
    val name: String,
    val email: String,
    val password: String,
)