package presentation.login

import domain.model.user.User

sealed interface LoginState {
    data object Initial: LoginState
    data object Loading: LoginState
    data class Success(val user: User): LoginState
    data class Error(val message: String): LoginState
}