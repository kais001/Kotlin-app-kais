package fr.isen.kais.thegreatestcocktailapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun RandomScreen() {
    val drinkState = remember { mutableStateOf<DrinkDto?>(null) }

    LaunchedEffect(Unit) {
        try {
            val response = NetworkManager.api.getRandomCocktail()
            drinkState.value = response.drinks?.firstOrNull()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    DetailCocktailScreen(drink = drinkState.value)
}