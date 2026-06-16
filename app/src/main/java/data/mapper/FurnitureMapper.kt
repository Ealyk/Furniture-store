package data.mapper

import data.entity.FurnitureEntity
import domain.model.furniture.Furniture
import domain.model.furniture.FurnitureCategory


fun FurnitureEntity.toDomain(): Furniture {

    return Furniture(
        id = id,
        name = name,
        category = FurnitureCategory.valueOf(category),
        style = style,
        price = price,
        quantity = quantity
    )
}