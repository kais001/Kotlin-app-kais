package fr.isen.kais.thegreatestcocktailapp

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.draw.clip
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailCocktailScreen(
    title: String = "Celtia",
    categories: String = "Cocktail • Alcoholic",
    glass: String = "Highball glass",
    ingredients: List<String> = listOf("harissa", "birra", "foul", "homs", "thoum"),
    recipe: String = "lbirra hkok w dharben zok"
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cocktail detail") },
                actions = {
                    IconButton(onClick = {
                        Toast.makeText(context, "Added to favorites!", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(Icons.Filled.Favorite, contentDescription = "Favorite")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .background(colorResource(id = R.color.grey))

                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.celtia),
                contentDescription = "Cocktail image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .width(220.dp)
                    .size(250.dp)
                    .clip(CircleShape)
            )

            Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(categories, style = MaterialTheme.typography.bodyMedium)
            Text("Glass: $glass", style = MaterialTheme.typography.bodyMedium)

            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Ingredients", fontWeight = FontWeight.Bold)
                    ingredients.forEach { Text("• $it") }
                }
            }

            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Recipe", fontWeight = FontWeight.Bold)
                    Text(recipe)
                }
            }
        }
    }
}
