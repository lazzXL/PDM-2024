package pt.isel.http.dto.response

import kotlinx.serialization.Serializable
import pt.isel.domain.Email
import pt.isel.domain.User


@Serializable
data class UserInfoDto(
    val id: UInt,
    val name: String,
    val email: Email,
    val password: PasswordValidationInfo
) {
    fun toUser() = User(id, name, email)
}