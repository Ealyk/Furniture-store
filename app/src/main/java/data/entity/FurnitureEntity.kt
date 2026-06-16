package data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("furniture")
data class FurnitureEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val category: String,
    val style: String,
    val price: Double,
    val quantity: Int
)
