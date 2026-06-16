package presentation.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import domain.model.RegisterResult
import domain.usecase.RegisterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val registerUseCase: RegisterUseCase
): ViewModel() {
    private val _state = MutableStateFlow<RegisterState>(RegisterState.Initial)
    val state = _state.asStateFlow()

    fun register(login: String, password: String) {
        viewModelScope.launch {
            _state.value = RegisterState.Loading
            val result = registerUseCase(login, password)

            when(result) {

                RegisterResult.Success -> {
                    _state.value = RegisterState.Success
                }
                RegisterResult.UserAlreadyExists -> {
                    _state.value = RegisterState.UserAlreadyExists
                }
            }
        }
    }


}