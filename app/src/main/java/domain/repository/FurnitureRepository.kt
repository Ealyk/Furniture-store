package domain.repository

import domain.model.furniture.Furniture

interface FurnitureRepository {
    suspend fun addFurniture(furniture: Furniture)

    suspend fun getAllFurniture(): List<Furniture>
}