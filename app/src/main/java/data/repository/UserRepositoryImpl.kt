package data.repository

import data.dao.UserDao
import data.entity.UserEntity
import data.mapper.toDomain
import data.utils.PasswordHasher
import domain.model.LoginResult
import domain.model.RegisterResult
import domain.model.user.UserRole
import domain.repository.UserRepository

class UserRepositoryImpl(
    private val userDao: UserDao
): UserRepository {
    override suspend fun register(login: String, password: String, role: UserRole): RegisterResult {

        val existingUser = userDao.getUserByLogin(login)
        if (existingUser != null) {
            return RegisterResult.UserAlreadyExists
        }

        val hash = PasswordHasher.hash(password)
        userDao.insert(
            UserEntity(
                login = login,
                passwordHash = hash,
                role = role.name
            )
        )
        return RegisterResult.Success
    }

    override suspend fun login(login: String, password: String): LoginResult {

        val userEntity = userDao.getUserByLogin(login) ?: return LoginResult.UserNotFound

        val hash = PasswordHasher.hash(password)
        if (hash != userEntity.passwordHash) {
            return LoginResult.WrongPassword
        }

        return LoginResult.Success(
            userEntity.toDomain()
        )
    }
}