package pt.isel.domain


//Constant used for validation
const val MAX_DESCRIPTION_LENGTH = 400
const val MIN_NAME_LENGTH = 4
const val MAX_NAME_LENGTH = 40

/**
 * Represents a channel in the system
 * @property id the unique identifier of the channel
 * @property name the name of the channel
 * @property adminId the user that created the channel
 * @property description a brief description of the channel
 * @property visibility the visibility of the channel
 */
data class Channel (
    val id : UInt,
    val name : String,
    val description : String,
    val adminId : UInt,
    val visibility: Visibility,
){
    init {
        require(name.length in MIN_NAME_LENGTH  .. MAX_NAME_LENGTH &&
                name.isNotBlank() &&
                description.length < MAX_DESCRIPTION_LENGTH
        )
    }
}

