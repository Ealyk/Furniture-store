package data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import data.dao.FurnitureDao
import data.dao.UserDao
import data.entity.FurnitureEntity
import data.entity.UserEntity

@Database (
    entities = [
        UserEntity::class,
        FurnitureEntity::class
    ],
    version = 2
)
abstract class AppDataBase: RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun furnitureDao(): FurnitureDao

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
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance

                instance
            }
        }
    }
}