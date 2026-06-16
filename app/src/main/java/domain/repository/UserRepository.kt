package domain.repository

import domain.model.LoginResult
import domain.model.RegisterResult
import domain.model.user.User
import domain.model.user.UserRole

interface UserRepository {

    suspend fun register(
        login: String,
        password: String,
        role: UserRole = UserRole.USER
    ): RegisterResult

    suspend fun login(
        login: String,
        password: String
    ): LoginResult
}