package pt.isel.domain

import kotlinx.serialization.Serializable


data class Participant(
    val id : UInt,
    val user: User,
    val channel: Channel,
    val permission : Permission
)



enum class Permission {
    READ_WRITE, READ_ONLY
}

@JvmInline
@Serializable
value class Email (val email: String) {
    init {
        require(email.contains("@") &&
                email.contains(".") &&
                email.length > MIN_NAME_LENGTH){
            "$email is not a valid email."
        }
    }
    override fun toString() = email
}