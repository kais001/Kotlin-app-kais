package fr.isen.kais.thegreatestcocktailapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

class CategoriesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                val categoriesState = remember { mutableStateOf<List<String>>(emptyList()) }

                LaunchedEffect(Unit) {
                    try {
                        val response = NetworkManager.api.getCategories()
                        categoriesState.value = response.drinks
                            ?.mapNotNull { it.strCategory }
                            ?.distinct()
                            ?: emptyList()
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }

                CategoriesScreen(categories = categoriesState.value)
            }
        }
    }
}