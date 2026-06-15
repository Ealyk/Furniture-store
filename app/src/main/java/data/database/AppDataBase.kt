package data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import data.dao.UserDao
import data.entity.UserEntity

@Database (
    entities = [
        UserEntity::class
    ],
    version = 1
)
abstract class AppDataBase: RoomDatabase() {

    abstract fun userDao(): UserDao

    companion object {

        @Volatile
        private var INSTANCE: AppDataBase? = null

        fun getInstance(
            context: Context
        ): AppDataBase {

            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "furniture_db"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}