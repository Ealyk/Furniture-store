package data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import data.entity.FurnitureEntity

@Dao
interface FurnitureDao {

    @Insert
    suspend fun insert(furniture: FurnitureEntity)

    @Query("SELECT * FROM furniture")
    suspend fun getAll(): List<FurnitureEntity>

    @Delete
    suspend fun delete(furniture: FurnitureEntity)

    @Update
    suspend fun update(furniture: FurnitureEntity)

}