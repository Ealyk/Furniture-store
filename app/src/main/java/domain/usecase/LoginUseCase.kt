package domain.usecase

import domain.model.LoginResult
import domain.repository.UserRepository

class LoginUseCase(private val repository: UserRepository) {

    suspend operator fun invoke(login: String, password: String): LoginResult {
        return repository.login(login, password)
    }
}