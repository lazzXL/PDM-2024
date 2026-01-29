package pt.isel.http.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class PasswordValidationInfo(
    val validationInfo: String
)