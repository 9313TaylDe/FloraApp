
package com.example.floraapp.ui.screens

import com.example.floraapp.ui.components.Recomendations
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AllInbox
import androidx.compose.material.icons.filled.ArrowCircleRight
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.floraapp.R
import com.example.floraapp.data.viewmodel.PlantViewModel
import com.example.floraapp.domain.model.PlantasModel
import com.example.floraapp.ui.colors.fundocardsuggestions
import com.example.floraapp.ui.colors.iconsColor
import com.example.floraapp.ui.colors.textFieldBorderColor
import com.example.floraapp.ui.colors.titleColor
import com.example.floraapp.ui.components.AppBottomBar
import com.example.floraapp.ui.components.BoasVindas

@Composable
fun Home_Screen(
    plantViewModel: PlantViewModel,
    onDetails: (Int) -> Unit,
    onAdd: () -> Unit,
    onHome: () -> Unit,
    onFavorites: () -> Unit,
    onSobre: () -> Unit,
    onPerfil: () -> Unit
) {

    val produtos by plantViewModel.pegarTodasAsPlantas.collectAsState()
    val carregando by plantViewModel._carregando.collectAsState()

    LaunchedEffect(Unit) {
        plantViewModel.reloadInitialPage()
    }

    HomeScreenContent(
        produtos = produtos,
        carregando = carregando,
        onDetails = onDetails,
        onAdd = onAdd,
        onHome = onHome,
        onFavorites = onFavorites,
        onSobre = onSobre,
        onPerfil = onPerfil,
        onRefresh = {
            plantViewModel.reloadInitialPage()
        },
        onReloadMore = {
            plantViewModel.reloadMorePlants()
        },
        onFavorite = { plantaAtualizada ->
            plantViewModel.updateFavorites(plantaAtualizada)
        }
    )
}

@Composable
fun HomeScreenContent(
    produtos: List<PlantasModel>,
    carregando: Boolean,
    onDetails: (Int) -> Unit,
    onAdd: () -> Unit,
    onHome: () -> Unit,
    onFavorites: () -> Unit,
    onSobre: () -> Unit,
    onPerfil: () -> Unit,
    onRefresh: () -> Unit,
    onReloadMore: () -> Unit,
    onFavorite: (PlantasModel) -> Unit
) {

    var searching by remember {
        mutableStateOf("")
    }

    val categorias = listOf(
        "Internas",
        "Externas",
        "Suculentas",
        "Flores"
    )

    fun categoriaIcon(cat: String) = when (cat) {
        "Internas" -> R.drawable.icon1
        "Externas" -> R.drawable.icon2
        "Suculentas" -> R.drawable.icon3
        else -> R.drawable.outline_local_florist_24
    }

    val filtered = produtos.filter {
        it.title.contains(
            searching.trim(),
            ignoreCase = true
        )
    }

    Scaffold(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxSize(),

        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    BoasVindas(
                        title = "Expedito",
                        textColor = titleColor,
                        textWeight = 17.sp
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.NotificationsNone,
                        contentDescription = "Notificações",
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        },

        bottomBar = {
            AppBottomBar(
                atualRoute = Rotas.HOME,
                onHome = onHome,
                onFavorites = onFavorites,
                onAdd = onAdd,
                onSobre = onSobre,
                onPerfil = onPerfil
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(10.dp)
        ) {

            TextField(
                value = searching,
                onValueChange = {
                    searching = it
                },
                placeholder = {
                    Text("Buscar plantas")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        textFieldBorderColor,
                        RoundedCornerShape(12.dp)
                    ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )


            Spacer(
                modifier = Modifier.height(10.dp)
            )

            Text(
                text = "Categorias",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                items(categorias) { cat ->

                    Column(
                        modifier = Modifier
                            .padding(6.dp)
                            .size(80.dp)
                            .background(
                                Color.White,
                                RoundedCornerShape(10.dp)
                            )
                            .border(
                                1.dp,
                                iconsColor,
                                RoundedCornerShape(10.dp)
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Icon(
                            painter = painterResource(
                                categoriaIcon(cat)
                            ),
                            contentDescription = null,
                            tint = iconsColor,
                            modifier = Modifier.size(30.dp)
                        )

                        Text(
                            text = cat,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .height(70.dp)
                    .background(
                        Color.Gray,
                        shape = RoundedCornerShape(10.dp)
                    ),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Row(
                    modifier = Modifier
                        .width(165.dp)
                        .padding(
                            start = 10.dp,
                            end = 10.dp,
                            top = 10.dp,
                            bottom = 10.dp
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.LocalFlorist,
                        contentDescription = null,
                        modifier = Modifier.size(33.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    Column {

                        Text(
                            text = "${produtos.size}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Total de plantas",
                            fontSize = 15.sp
                        )
                    }
                }

                VerticalDivider(
                    modifier = Modifier
                        .height(30.dp)
                        .align(Alignment.CenterVertically)
                )

                Row(
                    modifier = Modifier
                        .width(165.dp)
                        .padding(
                            start = 25.dp,
                            end = 10.dp,
                            top = 10.dp,
                            bottom = 10.dp
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.AllInbox,
                        contentDescription = null,
                        modifier = Modifier.size(33.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    Column {

                        Text(
                            text = "${filtered.size}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Encontrados",
                            fontSize = 15.sp
                        )
                    }
                }
            }

            if (filtered.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Nenhum produto encontrado")
                }

            } else {

                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    items(
                        filtered,
                        key = { it.id }
                    ) { planta ->

                        Recomendations(
                            plantasModel = planta,
                            irparaDetails = onDetails,
                            onAddToFavorite = { plantaAtualizada ->
                                onFavorite(plantaAtualizada)
                            }
                        )
                    }

                    item(
                        span = {
                            GridItemSpan(maxLineSpan)
                        }
                    ) {

                        Button(
                            modifier = Modifier.fillMaxWidth(),
                            enabled = !carregando,
                            colors = ButtonDefaults.buttonColors(
                                contentColor = Color.Gray,
                                containerColor = Color.Transparent
                            ),
                            onClick = {
                                onReloadMore()
                            }
                        ) {

                            Text(
                                text = if (carregando) {
                                    "Carregando..."
                                } else {
                                    "Carregar mais"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

// PREVIEW
@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun HomeScreenPreview() {

    val plantasFake = listOf(

        PlantasModel(
            id = 1,
            trefleId = null,
            title = "Costela de Adão",
            scientificName = "Monstera deliciosa",
            family = null,
            genus = null,
            description = "Planta ornamental",
            imageUrl = null,
            favorite = false,
            isCustom = false
        ),

        PlantasModel(
            id = 2,
            trefleId = null,
            title = "Samambaia",
            scientificName = "Nephrolepis exaltata",
            family = null,
            genus = null,
            description = "Planta para ambientes internos",
            imageUrl = null,
            favorite = false,
            isCustom = false
        ),

        PlantasModel(
            id = 3,
            trefleId = null,
            title = "Suculenta",
            scientificName = "Echeveria elegans",
            family = null,
            genus = null,
            description = "Planta ornamental",
            imageUrl = null,
            favorite = false,
            isCustom = false
        )
    )

    HomeScreenContent(
        produtos = plantasFake,
        carregando = false,
        onDetails = {},
        onAdd = {},
        onHome = {},
        onFavorites = {},
        onSobre = {},
        onPerfil = {},
        onRefresh = {},
        onReloadMore = {},
        onFavorite = {}
    )
}
