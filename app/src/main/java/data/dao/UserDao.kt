package data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import data.entity.UserEntity

@Dao
interface UserDao {
    @Insert
    suspend fun insert(
        userEntity: UserEntity
    )
    @Query(
        """
            SELECT * FROM users
            WHERE login=:login
        """
    )
    suspend fun getUsersByLogin(
        login: String
    ): UserEntity?
}