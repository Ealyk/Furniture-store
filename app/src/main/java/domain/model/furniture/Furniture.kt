package domain.model.furniture

data class Furniture(
    val id: Long,
    val name: String,
    val category: FurnitureCategory,
    val style: String,
    val price: Double,
    val quantity: Int
)