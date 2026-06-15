package domain.model

data class User(
    val id: Long,
    val login: String,
    val role: String
)
