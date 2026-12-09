package com.example.floraapp.data.repository

import com.example.floraapp.BuildConfig
import com.example.floraapp.data.dao.PlantaDao
import com.example.floraapp.data.mapper.toDomain
import com.example.floraapp.data.mapper.toEntity
import com.example.floraapp.data.remote.PlantasApiService
import com.example.floraapp.domain.model.PlantasModel
import com.example.floraapp.domain.repository.PlantaRepositoryDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlantRepositoryRemote(
    private val dao: PlantaDao, private val apiService: PlantasApiService
) : PlantaRepositoryDomain {

    val apiToken = BuildConfig.TREFLE_API_TOKEN

    init {
        println("TOKEN VAZIO: ${apiToken.isBlank()}")
        println("TOKEN TAMANHO: ${apiToken.length}")
    }

    override suspend fun getPlantsByApi(page: Int): List<PlantasModel> {
        val apiResponse = apiService.getPlants(token = apiToken, page = page)

        val plantas = apiResponse.data.map { dto ->
            val plantasApi = dto.toDomain()
            val existnte = dao.pegarPorTreledId(dto.id)

            plantasApi.copy(
                id = existnte?.id ?: 0,
                favorite = existnte?.favorite ?: false,
                isCustom = existnte?.isCustom ?: false
            )
        }

        plantas.forEach { planta ->
            dao.inserir(planta.toEntity())
        }

        return plantas
    }


    override suspend fun searchPlantas(search: String): List<PlantasModel> {
        val apiResponse = apiService.searchPlants(token = apiToken, query = search)

        return apiResponse.data.map { pesquisa ->
            pesquisa.toDomain()
        }
    }

    override suspend fun refresh(page: Int) {

        val apiResponse = apiService.getPlants(token = apiToken, page = page, per_page = 30)

        apiResponse.data.forEach { planta ->
            val plantaApi = planta.toDomain()

            val exitsPlant = plantaApi.trefleId?.let { trefledId ->
                dao.pegarPorTreledId(trefledId)
            }

            val releasePlant = plantaApi.copy(
                id = exitsPlant?.id ?: 0,
                favorite = exitsPlant?.favorite ?: false,
                isCustom = exitsPlant?.isCustom ?: false
            )

            dao.inserir(releasePlant.toEntity())
        }
    }

//   ROOM -----------------------------------------

    override suspend fun deletePlant(plantasModel: PlantasModel) {
        dao.deletar(plantasModel.toEntity())
    }

    override suspend fun insertPlanta(plantas: PlantasModel) {
        dao.inserir(plantas.toEntity())
    }


    override suspend fun updateFavorite(id: Int, favorite: Boolean) {
        dao.updateFavorite(id, favorite)
        try {

            if (favorite) {
                print("Adicionado aos favoritos")
            } else {
                print("Removido dos favoritos")
            }
        } catch (e: Exception) {
            e.printStackTrace()
            print("Erro ao adicionar ${e.message}")
        }
    }

    override suspend fun updatePlanta(plantas: PlantasModel) {
        dao.atualizar(plantas.toEntity())
    }

    override fun observeAll(): Flow<List<PlantasModel>> {
        return dao.pegarTodos().map { list -> list.map { it.toDomain() } }
    }

    override fun observeById(id: Int): Flow<PlantasModel?> {
        return dao.pegarPorId(id).map { ids ->
            ids?.toDomain()
        }
    }
}