package data.repository

import data.dao.FurnitureDao
import domain.model.furniture.Furniture
import domain.repository.FurnitureRepository

class FurnitureRepositoryImpl(
    private val furnitureDao: FurnitureDao
): FurnitureRepository {
    override suspend fun addFurniture(furniture: Furniture) {
        TODO("Not yet implemented")
    }

    override suspend fun getAllFurniture(): List<Furniture> {
        TODO("Not yet implemented")
    }
}