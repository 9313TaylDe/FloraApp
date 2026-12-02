package com.example.floraapp.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.floraapp.data.dao.PlantaDao
import com.example.floraapp.data.remote.PlantasApiService
import com.example.floraapp.domain.model.PlantasModel
import com.example.floraapp.domain.repository.PlantaRepositoryDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okio.IOException
import kotlin.io.print


//    Marshmello - Keep it Mello ft. Omar LinX (Official Music Video)


class PLantViewMode(
    private val plantaRepositoryDomain: PlantaRepositoryDomain
) : ViewModel() {

    private val _carregando = MutableStateFlow(false)
    private var _paginaIinicial = 0
    private var _paginaAtual = 0
    private val _TodasAsPlantas = MutableStateFlow<List<PlantasModel>>(emptyList())
    private var _message = ""

    val pegarTodasAsPlantas = plantaRepositoryDomain.observeAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000), initialValue = emptyList()
    )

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

    suspend fun reloadMorePlants(pagina: Int = _paginaAtual) {
        if (_carregando.value) return
        _carregando.value = true
        _paginaAtual++

        try {
            val paginaAnterior = plantaRepositoryDomain.getPlantsByApi(pagina)
            _TodasAsPlantas.update { novaPagina ->
                novaPagina + paginaAnterior
            }
            _paginaIinicial = pagina
        } catch (e: Exception) {
            e.printStackTrace()
        } catch (e: IOException) {
            print("Erro na sua conexão de internet")
        } finally {
            _carregando.value = false
        }
    }

    suspend fun reloadInitialPage(pagina: Int = _paginaAtual) {
        viewModelScope.launch {
            if (_carregando.value) return@launch
            _carregando.value = true

            try {
                val paginaIncicial = plantaRepositoryDomain.getPlantsByApi(pagina)
                _TodasAsPlantas.value = paginaIncicial
                _paginaIinicial = pagina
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


    suspend fun updateFavorites(plantasModel: PlantasModel) {
        viewModelScope.launch {
            try {
                val newToFavorite = plantaRepositoryDomain.updateFavorite(
                    plantasModel.id,
                    plantasModel.favorite
                )

                _message = if (plantasModel.favorite) {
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
            _message = ""
        }
    }



    //    ROOM -----------------------------------------------------

    suspend fun inserPlant(plantasModel: PlantasModel) {
        return plantaRepositoryDomain.insertPlanta(plantasModel)
    }

    suspend fun updatePlant(plantasModel: PlantasModel) {
        viewModelScope.launch {
            plantaRepositoryDomain.updatePlanta(plantasModel)
        }
    }

    suspend fun deletePlant(plantasModel: PlantasModel) {
        viewModelScope.launch {
            plantaRepositoryDomain.deletePLanta(plantasModel)
        }
    }

     fun getById(id: Int): Flow<PlantasModel?> {

        return plantaRepositoryDomain.observeById(id)

    }

}


//    Marshmello - Keep it Mello ft. Omar LinX (Official Music Video)
