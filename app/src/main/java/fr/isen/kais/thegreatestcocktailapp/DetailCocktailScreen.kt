package fr.isen.kais.thegreatestcocktailapp

import android.app.Activity
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailCocktailScreen(
    drink: DrinkDto?,
    enableFavoriteStorage: Boolean = true
) {
    val context = LocalContext.current
    val drinkId = drink?.idDrink.orEmpty()

    val isFavorite = remember(drinkId) {
        mutableStateOf(
            if (drinkId.isNotBlank()) FavoritesManager.isFavorite(context, drinkId) else false
        )
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            CenterAlignedTopAppBar(

                title = {
                    Text(
                        text = drink?.strDrink ?: "Cocktail",
                        color = Color.White
                    )
                },

                navigationIcon = {
                    val context = LocalContext.current

                    IconButton(
                        onClick = {
                            (context as? Activity)?.finish()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },

                actions = {
                    IconButton(
                        onClick = {
                            if (enableFavoriteStorage && drinkId.isNotBlank()) {
                                FavoritesManager.toggleFavorite(context, drinkId)
                                isFavorite.value = FavoritesManager.isFavorite(context, drinkId)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (isFavorite.value)
                                Icons.Filled.Favorite
                            else
                                Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        if (drink == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "No cocktail data",
                    color = Color.White
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    AsyncImage(
                        model = drink.strDrinkThumb,
                        contentDescription = drink.strDrink,
                        modifier = Modifier
                            .size(380.dp)
                            .clip(CircleShape)
                            .border(3.dp, Color.White, CircleShape)
                    )
                }

                item {
                    Text(
                        text = drink.strDrink ?: "Unknown cocktail",
                        color = Color.White
                    )
                }

                item {
                    Text(
                        text = "Category: ${drink.strCategory ?: "Unknown"}",
                        color = Color.White
                    )
                }

                item {
                    Text(
                        text = "Type: ${drink.strAlcoholic ?: "Unknown"}",
                        color = Color.White
                    )
                }

                item {
                    Text(
                        text = "Glass: ${drink.strGlass ?: "Unknown"}",
                        color = Color.White
                    )
                }

                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0x22FFFFFF)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Ingredients",
                                color = Color.White
                            )

                            drink.ingredientsList().forEach { ingredient ->
                                Text(
                                    text = "• $ingredient",
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0x22FFFFFF)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Recipe",
                                color = Color.White
                            )

                            Text(
                                text = drink.strInstructions ?: "No instructions",
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}