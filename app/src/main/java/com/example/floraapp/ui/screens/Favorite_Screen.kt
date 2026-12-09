package com.example.floraapp.ui.screens

import Rotas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.floraapp.data.viewmodel.PlantViewModel
import com.example.floraapp.domain.model.PlantasModel
import com.example.floraapp.ui.components.AppBottomBar
import com.example.floraapp.ui.components.Recomendations

@Composable
fun Favorite_Screen(
    onHome: () -> Unit,
    onFavorites: () -> Unit,
    onAdd: () -> Unit,
    onSobre: () -> Unit,
    onPerfil: () -> Unit,
    onBack: () -> Unit,
    plantaviewmodel: PlantViewModel
) {
    val selecionados = remember { mutableStateListOf<Int>() }

    val prod by plantaviewmodel.pegarTodasAsPlantas.collectAsState()
    val filtered = prod.filter { it.favorite }

    fun toggleitem(item: PlantasModel) {
        val id = item.id
        if (selecionados.contains(id)) {
            selecionados.remove(id)
        } else {
            selecionados.add(id)
        }
    }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.padding(horizontal = 6.dp),
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .offset(x = 10.dp, y = 10.dp)
                            .zIndex(10f)
                            .align(Alignment.TopStart)
                            .clip(RoundedCornerShape(100.dp))
                            .background(Color.Black.copy(alpha = 0.35f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Voltar para a tela home",
                            tint = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier
                                .padding(14.dp)
                                .size(22.dp)
                        )
                    }

                }

                Text(
                    "Meus favoritos",
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.Start),
                    textAlign = TextAlign.Center
                )

                if (selecionados.isNotEmpty()) {
                    IconButton(onClick = {
                        selecionados.toList().forEach { selecionadoItem ->
                            val item = filtered.find { it.id == selecionadoItem }

                            if (item != null) {
                                plantaviewmodel.updateFavorites(

                                    item.copy(favorite = false)
                                )
                            }
                        }
                        selecionados.clear()
                    }) {
                        Icon(
                            imageVector = Icons.Default.Delete, "", tint = Color.Red
                        )
                    }
                }
            }
        },

        bottomBar = {
            AppBottomBar(
                atualRoute = Rotas.FAVORITES,
                onHome = onHome,
                onFavorites = onFavorites,
                onAdd = onAdd,
                onSobre = onSobre,
                onPerfil = onPerfil
            )
        },
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxSize(),
    ) { paddingValues ->

        if (filtered.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Você ainda não tem favoritos ❤️")
            }

        } else {

            LazyVerticalGrid(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(15.dp),
                columns = GridCells.Fixed(2)
            ) {
                items(filtered) { favoritos ->
                    Recomendations(
                        selecionado = favoritos.id in selecionados,
                        plantasModel = favoritos,
                        onAddToFavorite = { plantaAtualizzada ->
                            plantaviewmodel.updateFavorites(plantaAtualizzada)
                        },
                        onCardClick = {
                            toggleitem(favoritos)
                        },
                        irparaDetails = {}
                    )
                }
            }
        }
    }
}