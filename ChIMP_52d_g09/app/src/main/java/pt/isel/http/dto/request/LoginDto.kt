package pt.isel.http.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class LoginDto(
    val name: String,
    val password: String,
)