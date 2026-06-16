package presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import domain.model.LoginResult
import domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase
): ViewModel() {
    private val _state = MutableStateFlow<LoginState>(
        LoginState.Initial
    )
    val state = _state.asStateFlow()

    fun login(login: String, password: String) {
        viewModelScope.launch {
            _state.value = LoginState.Loading

            val result = loginUseCase(login, password)
            when(result) {
                is LoginResult.Success ->
                    _state.value = LoginState.Success(result.user)
                is LoginResult.WrongPassword ->
                    _state.value = LoginState.Error("Неверный пароль")
                is LoginResult.UserNotFound ->
                    _state.value = LoginState.Error("Пользователь не найден")
            }
        }
    }
}