package fr.isen.kais.thegreatestcocktailapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class CategoriesActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {

                val categories = listOf(
                    "Beer",
                    "Cocktail",
                    "Cocoa",
                    "Coffee",
                    "Shot",
                    "Soft Drink",
                    "Ordinary Drink",
                    "Punch / Party Drink",
                    "Other / Unknown"
                )

                CategoriesScreen(
                    categories = categories,
                    onCategoryClick = { selectedCategory ->

                        // Start DrinksActivity and send category
                        val intent = Intent(this, DrinksActivity::class.java)
                        intent.putExtra("category", selectedCategory)
                        startActivity(intent)

                    }
                )
            }
        }
    }
}
