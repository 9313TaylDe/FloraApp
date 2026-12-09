package com.example.floraapp.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.floraapp.domain.model.PlantasModel
import com.example.floraapp.domain.repository.PlantaRepositoryDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okio.IOException
import kotlin.io.print


//    Marshmello - Keep it Mello ft. Omar LinX (Official Music Video)


class PlantViewModel(
    private val plantaRepositoryDomain: PlantaRepositoryDomain
) : ViewModel() {

    val _carregando = MutableStateFlow(false)
    var _paginaIinicial = 0
    var _paginaAtual = 0
    val _TodasAsPlantas = MutableStateFlow<List<PlantasModel>>(emptyList())

    var _message = MutableStateFlow("")

    init {
        viewModelScope.launch {
            plantaRepositoryDomain.observeAll().collect { plantas ->
                _TodasAsPlantas.value = plantas
            }
        }
    }

    val pegarTodasAsPlantas = _TodasAsPlantas.asStateFlow()

    suspend fun getAllPlants(page: Int): List<PlantasModel> {

        return plantaRepositoryDomain.getPlantsByApi(page)
    }

    suspend fun getDetailsPLant(id: Int): Flow<PlantasModel?> {
        return plantaRepositoryDomain.observeById(id)
    }

    suspend fun paginaAtualo(pagina: Int) {
        viewModelScope.launch {
            _paginaIinicial = pagina
        }
    }

    fun reloadMorePlants() {

        if (_carregando.value) return
        viewModelScope.launch {
            _carregando.value = true
            val proxima_pagina = _paginaAtual + 1

            try {
                val novasPlantas = plantaRepositoryDomain.getPlantsByApi(proxima_pagina)

                if (novasPlantas.isNotEmpty()) {
                    _TodasAsPlantas.update { novaPagina ->
                        novaPagina + novasPlantas
                    }

                }
                _paginaIinicial = proxima_pagina
            } catch (e: Exception) {
                e.printStackTrace()
            } catch (e: IOException) {
                print("Erro na sua conexão de internet")
            } finally {
                _carregando.value = false
            }
        }
    }

    fun reloadInitialPage(pagina: Int = 1) {
        viewModelScope.launch {
            if (_carregando.value) return@launch
            _carregando.value = true

            try {
                val plantas = plantaRepositoryDomain.getPlantsByApi(pagina)
                _TodasAsPlantas.value = plantas
                _paginaAtual = pagina
            } catch (e: Exception) {
                e.printStackTrace()
            } catch (e: IOException) {
                print("Erro com a suaq conexão com a internet")
            } finally {
                _carregando.value = false
            }
        }
    }

    suspend fun searchPlant(search: String): List<PlantasModel> {
        return plantaRepositoryDomain.searchPlantas(search)
    }


    fun updateFavorites(plantasModel: PlantasModel) {
        viewModelScope.launch {
            try {
                val newToFavorite = plantaRepositoryDomain.updateFavorite(
                    plantasModel.id,
                    plantasModel.favorite
                )


                _message.value = if (plantasModel.favorite) {
                    "Adicionado aos favoritos"
                } else {
                    "Removido dos favoritos"
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    fun cleanMessage() {
        viewModelScope.launch {
            _message.value = ""
        }
    }


    //    ROOM -----------------------------------------------------

    suspend fun inserPlant(plantasModel: PlantasModel) {
        return plantaRepositoryDomain.insertPlanta(plantasModel)
    }

    fun updatePlant(plantasModel: PlantasModel) {
        viewModelScope.launch {
            plantaRepositoryDomain.updatePlanta(plantasModel)
        }
    }

    fun deletePlant(plantasModel: PlantasModel) {
        viewModelScope.launch {
            plantaRepositoryDomain.deletePlant(plantasModel)
        }
    }

    fun getById(id: Int): Flow<PlantasModel?> {

        return plantaRepositoryDomain.observeById(id)

    }

}


//    Marshmello - Keep it Mello ft. Omar LinX (Official Music Video)
