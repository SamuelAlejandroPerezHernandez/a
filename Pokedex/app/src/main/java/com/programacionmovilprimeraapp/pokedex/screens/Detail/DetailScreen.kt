package com.programacionmovilprimeraapp.pokedex.screens.Detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.programacionmovilprimeraapp.pokedex.domain.DetailModel
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Detail(
    id: Int
){
    val viewModel: DetailViewModel = viewModel()

    LaunchedEffect(id){
        viewModel.loadPokemon(id)
    }

    val pokemon by viewModel.pokemon.collectAsState()

    Scaffold(
        topBar    = { PokedexTopBar(pokemon) },
        bottomBar = { PokedexBottomBar() }
    ) { innerPadding ->
        DetailContent(innerPadding, pokemon)
    }
}

@Composable
fun PokedexTopBar(pokemon: DetailModel?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFCC0000))
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {

        Row(
            modifier = Modifier.align(Alignment.CenterStart),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(Color(0xFFFF5252), Color(0xFFFFD740), Color(0xFF69F0AE)).forEach { color ->
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .background(color, CircleShape)
                )
            }
        }

        Text(
            text = pokemon?.name?.uppercase() ?: "POKÉDEX",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun PokedexBottomBar() {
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
fun DetailContent(
    padding: PaddingValues,
    pokemon: DetailModel?
){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFCC0000))
            .padding(padding)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ){
        item{
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1A1A1A), RoundedCornerShape(12.dp))
                    .padding(6.dp)
                    .background(Color(0xFFFFFFFF), RoundedCornerShape(8.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally)
            ){
                item{
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF1A1A1A), RoundedCornerShape(10.dp))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ){
                        AsyncImage(
                            model = pokemon?.sprite,
                            contentDescription = "pokemonSprite",
                            modifier = Modifier
                                .size(115.dp)
                                .clip(RoundedCornerShape(4.dp))
                        )

                        Text(
                            text = "NORMAL",
                            color = Color(0xFF4A5C00),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }

                item{
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF1A1A1A), RoundedCornerShape(10.dp))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ){
                        AsyncImage(
                            model = pokemon?.shinySprite,
                            contentDescription = "pokemonSprite",
                            modifier = Modifier
                                .size(115.dp)
                                .clip(RoundedCornerShape(4.dp))
                        )

                        Text(
                            text = "NORMAL",
                            color = Color(0xFF4A5C00),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }
        }

        item{
            Text(text = pokemon?.name?:"",
                color = Color(0xFFFFD700),
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 3.sp)
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ){
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color(0xFFE4E4DC), RoundedCornerShape(8.dp))
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ){
                    Text(
                        text = "PESO",
                        color = Color(0xFF888880),
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 2.sp
                    )
                    Text(
                        text = pokemon?.weight.toString(),
                        color = Color(0xFF1C1C1C),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color(0xFFE4E4DC), RoundedCornerShape(8.dp))
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ){
                    Text(
                        text = "ALTURA",
                        color = Color(0xFF888880),
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 2.sp
                    )
                    Text(
                        text = pokemon?.height.toString(),
                        color = Color(0xFF1C1C1C),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE4E4DC), RoundedCornerShape(8.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ){
                Text(
                    text = "EXP BASE",
                    color = Color(0xFF888880),
                    fontSize = 18.sp,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 2.sp
                )
                Text(
                    text = pokemon?.baseExperience.toString(),
                    color = Color(0xFF1C1C1C),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.Monospace
                )
            }
        }

        items(pokemon?.types ?: emptyList()){ type ->
            Text(
                text = type,
                color = Color(0xFF1C1C1C),
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 2.sp,
                modifier = Modifier
                    .background(Color(0xFFFFFFFF), RoundedCornerShape(20.dp))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        items(pokemon?.abilities ?: emptyList()){ ability ->
            Text(
                text = ability,
                color = Color(0xFF444440),
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 1.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE4E4DC), RoundedCornerShape(8.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            )
        }

        items(pokemon?.stats ?: emptyList()){ stat ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE4E4DC), RoundedCornerShape(8.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = stat.name,
                    color = Color(0xFF888880),
                    fontSize = 16.sp,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 1.sp
                )
                Text(
                    text = stat.baseStat.toString(),
                    color = Color(0xFF1C1C1C),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}