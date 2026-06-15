package data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("users")
data class UserEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val login: String,
    val passwordHash: String,
    val role: String,

)
