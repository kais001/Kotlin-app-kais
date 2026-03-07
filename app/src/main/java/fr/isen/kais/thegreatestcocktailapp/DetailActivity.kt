package fr.isen.kais.thegreatestcocktailapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import fr.isen.kais.thegreatestcocktailapp.ui.theme.TheGreatestCocktailAppTheme

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val drinkId = intent.getStringExtra("drinkId").orEmpty()

        setContent {
            TheGreatestCocktailAppTheme {
                AppBackground {
                    val drinkState = remember { mutableStateOf<DrinkDto?>(null) }

                    LaunchedEffect(drinkId) {
                        try {
                            val response = NetworkManager.api.getDrinkById(drinkId)
                            drinkState.value = response.drinks?.firstOrNull()
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }

                    DetailCocktailScreen(drink = drinkState.value)
                }
            }
        }
    }
}