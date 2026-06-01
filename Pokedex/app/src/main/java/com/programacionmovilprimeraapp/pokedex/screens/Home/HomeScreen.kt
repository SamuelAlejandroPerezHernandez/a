package com.programacionmovilprimeraapp.pokedex.screens.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.programacionmovilprimeraapp.pokedex.domain.PokedexModel
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun Home(
    goToDetail: (Int) -> Unit
){
    val viewModel: HomeViewModel = viewModel()

    val pokedex by viewModel.pokdedex.collectAsState()

    Scaffold(
        topBar = {
            HomeTopBar()
        },

        bottomBar = {
            HomeBottomBar()
        }
    ){
            innerPadding ->
        HomeContent(innerPadding, pokedex, goToDetail)
    }
}

@Composable
fun HomeTopBar(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFCC0000))
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ){

        Row(
            modifier = Modifier.align(Alignment.CenterStart),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(
                Color(0xFFFF5252),
                Color(0xFFFFD740),
                Color(0xFF69F0AE)
            ).forEach { color ->

                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .background(color, CircleShape)
                )
            }
        }

        Text(
            text = "POKÉDEX",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun HomeBottomBar(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFCC0000))
            .navigationBarsPadding()
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = "https://cdn.cdon.com/media-dynamic/images/product/cloud/store/Doormats/000/217/705/659/217657734-391376926-11453-org.jpg?cache=134119488840922188&imWidth=600",
            contentDescription = "Pokéball",
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(Color.White, CircleShape)
        )
    }
}

@Composable
fun HomeContent(
    padding: PaddingValues,
    pokedex: List<PokedexModel>,
    goToDetail: (Int) -> Unit
){
    LazyColumn(
        modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .background(Color(0xFFCC0000)),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp)
    ){
        items(pokedex){
            item ->
            Card(
                onClick = {goToDetail(item.id)},

                shape = RoundedCornerShape(16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE4E4DC)
                ),

                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )
            ){
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),

                    verticalAlignment = Alignment.CenterVertically,

                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ){
                    Box(
                        modifier = Modifier
                            .background(
                                Color(0xFF1A1A1A),
                                RoundedCornerShape(10.dp)
                            )
                            .padding(horizontal = 16.dp, vertical = 12.dp),

                        contentAlignment = Alignment.Center
                    ){
                        AsyncImage(
                            model = item.image,
                            contentDescription = "pokemon",
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(6.dp))
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(text = item.name,
                            color = Color(0xFF1C1C1C),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.Monospace)

                        Text(text = item.id.toString(),
                            color = Color(0xFF888880),
                            fontSize = 20.sp,
                            fontFamily = FontFamily.Monospace)
                    }
                }
            }
        }
    }
}