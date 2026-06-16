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
    suspend fun getUserByLogin(login: String): UserEntity?

    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<UserEntity>


}