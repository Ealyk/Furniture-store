package domain.model.user

import domain.model.user.UserRole

data class User(
    val id: Long,
    val login: String,
    val role: UserRole
)