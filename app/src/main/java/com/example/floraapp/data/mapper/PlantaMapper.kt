package com.example.floraapp.data.mapper

import com.example.floraapp.data.dto.PlantaDto
import com.example.floraapp.data.entitys.Plantas
import com.example.floraapp.domain.model.PlantasModel

fun PlantasModel.toEntity(): Plantas {
    return Plantas(
        title = title,
        trefleId = id,
        genus = genus,
        scientificName = scientificName,
        imageUrl = imageUrl ?: "",
        family = family,
        isCustom = false,
        favorite = favorite,
        id = id
    )
}


fun PlantaDto.toDomain(): PlantasModel {
    return PlantasModel(
        trefleId = id,
        favorite = false,
        family = family, isCustom = false,
        title = commonName ?: scientificName,
        imageUrl = imageUrl ?: "",
        scientificName = scientificName, genus = genus,
        description = "",
        id = id

    )
}

fun Plantas.toDomain(): PlantasModel{
    return PlantasModel(
        
    )
}