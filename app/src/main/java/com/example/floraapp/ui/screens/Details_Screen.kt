package com.example.floraapp.ui.screens

import com.example.floraapp.ui.components.Recomendations
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import coil.compose.AsyncImage
import com.example.floraapp.R
import com.example.floraapp.data.viewmodel.PlantViewModel
import com.example.floraapp.domain.model.PlantasModel

@Composable
fun Details_Screen(
    id: Int,
    plantaViewModel: PlantViewModel,
    voltar: () -> Unit,
    onAddFavorito: (PlantasModel) -> Unit,
    irparaAtualizar: () -> Unit
) {
    val message by plantaViewModel._message.collectAsState()
    val pegarTodosPlantas by plantaViewModel.pegarTodasAsPlantas.collectAsState()
    val planta by plantaViewModel.getById(id)
        .collectAsState(initial = null)

    val context = LocalContext.current

    LaunchedEffect(message) {

        plantaViewModel.cleanMessage()
    }

    if (planta == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val plantaAtual = planta!!

    val imagem: Any = plantaAtual.imageUrl
        ?.takeIf { it.isNotEmpty() }
        ?.let { Uri.parse(it) }
        ?: R.drawable.outline_local_florist_24

    Scaffold(
        modifier = Modifier
            .statusBarsPadding()
            .padding(),
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {


            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                IconButton(
                    onClick = voltar,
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
                AsyncImage(
                    model = imagem,
                    contentDescription = plantaAtual.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.55f),
                    contentScale = ContentScale.Crop
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.58f)
                        .align(Alignment.BottomCenter),
                    shape = RoundedCornerShape(
                        topStart = 32.dp,
                        topEnd = 32.dp
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp)
                    ) {

                        Text(
                            ("Nome: ${plantaAtual.title}"),
                            fontSize = 28.sp
                        )
                        Spacer(Modifier.height(5.dp))

                        Text(
                            text = ("Nome cientifíco: ${plantaAtual.scientificName}"),
                            fontSize = 17.sp
                        )


                        Text(
                            text = ("Gênero: ${plantaAtual.genus ?: "desconhecido"}"),
                            fontSize = 17.sp

                        )
                        Text(
                            text = ("Familia: ${plantaAtual.family ?: "desconhecida"}"),
                            fontSize = 18.sp

                        )
                       if(plantaAtual.favorite){
                           Icon(
                               modifier = Modifier.clickable {
                                   onAddFavorito(
                                       plantaAtual.copy(
                                           favorite = !plantaAtual.favorite
                                       )
                                   )
                               },
                               imageVector = if (plantaAtual.favorite) {
                                   Icons.Default.Favorite
                               } else {
                                   Icons.Default.FavoriteBorder
                               },
                               contentDescription = "Favoritar planta"
                           )
                       }else {
                           ""
                       }
                        Spacer(Modifier.weight(1f))


                        Text(
                            "Sugestões", fontSize = 31.sp
                        )
                        LazyRow(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(pegarTodosPlantas.take(10)) { planta ->
                                Recomendations(
                                    plantasModel = planta, irparaDetails = {},
                                    onAddToFavorite = {}
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {


                            Spacer(modifier = Modifier.width(10.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailsScreenContent(
    plantaAtual: PlantasModel,
    plantas: List<PlantasModel>,
    voltar: () -> Unit,
    onAddFavorito: (PlantasModel) -> Unit,
    irparaAtualizar: () -> Unit
) {
    Scaffold(
        modifier = Modifier
            .statusBarsPadding()
            .padding(),
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {


            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                IconButton(
                    onClick = voltar,
                    modifier = Modifier
                        .offset(x = 10.dp, y = 10.dp)
                        .zIndex(10f)
                        .align(Alignment.TopStart)
                        .clip(RoundedCornerShape(100.dp)),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBackIosNew,
                        contentDescription = "Voltar para a tela home",
                        tint = Color.Black.copy(alpha = 0.9f),
                        modifier = Modifier
                            .padding(14.dp)
                            .size(29.dp)
                    )
                }
                AsyncImage(
                    model = plantaAtual.imageUrl,
                    contentDescription = plantaAtual.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.55f),
                    contentScale = ContentScale.Crop
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.58f)
                        .align(Alignment.BottomCenter),
                    shape = RoundedCornerShape(
                        topStart = 32.dp,
                        topEnd = 32.dp
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp)
                    ) {
                        Text(
                            ("Nome: ${plantaAtual.title}"),
                            fontSize = 28.sp
                        )
                        Spacer(Modifier.height(5.dp))

                        Text(
                            text = ("Nome cientifíco: ${plantaAtual.scientificName}"),
                            fontSize = 17.sp
                        )


                        Text(
                            text = ("Gênero: ${plantaAtual.genus ?: "desconhecido"}"),
                            fontSize = 17.sp

                        )
                        Text(
                            text = ("Familia: ${plantaAtual.family ?: "desconhecida"}"),
                            fontSize = 18.sp

                        )
                        Spacer(Modifier.weight(1f))
                        Text(
                            "Sugestões", fontSize = 31.sp
                        )
                        LazyRow(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(plantas.take(10)) { planta ->
                                Recomendations(
                                    plantasModel = plantaAtual,
                                    irparaDetails = {},
                                    onAddToFavorite = {}
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Spacer(modifier = Modifier.width(10.dp))
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DetailsScreenPreview() {
    val planta = PlantasModel(
        id = 1,
        trefleId = 123,
        title = "Costela-de-Adão",
        scientificName = "Monstera deliciosa",
        family = "Araceae",
        genus = "Monstera",
        description = "Planta tropical ornamental.",
        imageUrl = null,
        favorite = false,
        isCustom = false
    )

    DetailsScreenContent(
        plantaAtual = planta,
        plantas = listOf(planta),
        voltar = {},
        onAddFavorito = {},
        irparaAtualizar = {}
    )
}