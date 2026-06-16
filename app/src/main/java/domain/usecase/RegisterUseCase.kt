package domain.usecase

import domain.model.RegisterResult
import domain.repository.UserRepository

class RegisterUseCase(private val repository: UserRepository) {

    suspend operator fun invoke(login: String, password: String): RegisterResult {
        return repository.register(
            login = login,
            password = password
        )
    }
}