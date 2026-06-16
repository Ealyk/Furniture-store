package domain.model

import domain.model.user.User

sealed interface LoginResult {
    data class Success(
        val user: User
    ) : LoginResult

    data object WrongPassword
        : LoginResult

    data object UserNotFound
        : LoginResult
}