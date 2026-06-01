package com.programacionmovilprimeraapp.pokedex.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.programacionmovilprimeraapp.pokedex.data.dto.PokemonDetailDto
import com.programacionmovilprimeraapp.pokedex.screens.Detail.Detail
import com.programacionmovilprimeraapp.pokedex.screens.Home.Home

@Composable
fun NavigationWrapper(){
    val backStack = rememberNavBackStack(Routes.home)

    NavDisplay(
        backStack = backStack,

        onBack = {
            backStack.removeLastOrNull()
        },

        entryProvider = entryProvider{
            entry<Routes.home>{
                Home(
                    goToDetail = {
                        id ->
                        backStack.add(Routes.detail(id))
                    }
                )
            }

            entry<Routes.detail>{
                Detail(
                    id = it.id

                )
            }
        }
    )
}