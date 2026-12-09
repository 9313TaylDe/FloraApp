package com.example.floraapp.data.remote

import com.example.floraapp.data.dto.PlantaDetalheDto
import com.example.floraapp.data.dto.PlantasResponseDto

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PlantaAPiService {
    @GET("plants")
    suspend fun getAllPlantas(
        @Query("token") token: String,
        @Query("page") page: Int,
        @Query("per_page") per_page: Int = 20
    ): PlantasResponseDto

    @GET("plants/{id}")
    suspend fun getById(
        @Path("id") id: Int,
        @Query("token") token: String
    ): PlantaDetalheDto


    @GET("plants/search")
    suspend fun searchPlants(
        @Query("token") token: String,
        @Query("q") query: String,
        @Query("per_page") per_page: Int
    ): PlantasResponseDto

}