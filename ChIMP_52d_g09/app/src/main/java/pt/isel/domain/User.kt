package pt.isel.domain

data class User (
    val id : UInt,
    val name : String,
    val email : Email
){
    init {
        require(name.length in MIN_NAME_LENGTH  .. MAX_NAME_LENGTH &&
                name.isNotBlank()
        )
    }
}
