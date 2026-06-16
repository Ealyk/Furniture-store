package data.mapper

import data.entity.UserEntity
import domain.model.user.User
import domain.model.user.UserRole

fun UserEntity.toDomain(): User {
        return User (
            id = id,
            login = login,
            role = UserRole.valueOf(role)
        )
}

fun User.toEntity(passwordHash: String): UserEntity {
    return UserEntity(
        id = id,
        login = login,
        passwordHash = passwordHash,
        role = role.name
    )
}
