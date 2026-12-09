package com.example.floraapp.data.mapper

import com.example.floraapp.data.dto.PlantaDto
import com.example.floraapp.data.entitys.Plantas
import com.example.floraapp.domain.model.PlantasModel

fun PlantasModel.toEntity(): Plantas {
    return Plantas(
        id = id,
        trefleId = trefleId,
        title = title,
        family = family,
        scientificName = scientificName,
        genus = genus,
        isCustom = isCustom,
        favorite = favorite,
        imageUrl = imageUrl
    )
}

fun PlantaDto.toDomain(): PlantasModel {
    return PlantasModel(
        id = id,
        trefleId = id,
        title = commonName ?: scientificName,
        family = family,
        favorite = false,
        genus = genus,
        isCustom = false,
        imageUrl = imageUrl,
        scientificName = scientificName,
        description = ""
    )
}

fun Plantas.toDomain(): PlantasModel {
    return PlantasModel(
        id = id,
        trefleId = trefleId,
        favorite = favorite,
        imageUrl = imageUrl,
        isCustom = isCustom,
        description = "",
        scientificName = scientificName,
        title = title,
        genus = genus,
        family = family

    )
}