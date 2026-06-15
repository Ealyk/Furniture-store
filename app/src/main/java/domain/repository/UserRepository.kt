package domain.repository

import domain.model.User

interface UserRepository {

    suspend fun register(
        login: String,
        password: String
    )

    suspend fun login(
        login: String,
        password: String
    ): User?
}