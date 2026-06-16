package domain.model

sealed interface RegisterResult {
    data object Success: RegisterResult
    data object UserAlreadyExists: RegisterResult
}