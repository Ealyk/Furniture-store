package presentation.register

sealed interface RegisterState {

    data object Initial : RegisterState

    data object Loading : RegisterState

    data object Success : RegisterState

    data object UserAlreadyExists : RegisterState

}