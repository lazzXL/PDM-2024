package pt.isel.domain

data class Token (
    val token: String
){
    init {
        require(token.isNotBlank())
    }
}