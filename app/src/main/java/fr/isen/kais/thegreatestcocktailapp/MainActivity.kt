package fr.isen.kais.thegreatestcocktailapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import fr.isen.kais.thegreatestcocktailapp.ui.theme.TheGreatestCocktailAppTheme

class MainActivity : ComponentActivity() {

    private val tag = "LIFECYCLE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "onCreate")

        setContent {
            TheGreatestCocktailAppTheme {
                CocktailApp()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(tag, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag, "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(tag, "onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag, "onDestroy")
    }
}

@Composable
fun CocktailApp() {
    val navController = rememberNavController()

    val items = listOf(
        BottomNavItem.Random,
        BottomNavItem.Categories,
        BottomNavItem.Search,
        BottomNavItem.Favorites
    )

    AppBackground {
        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0x22000000)
                ) {
                    val navBackStack = navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStack.value?.destination?.route

                    items.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    launchSingleTop = true
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    restoreState = true
                                }
                            },
                            icon = {
                                when (item.route) {
                                    "random" -> Icon(Icons.Default.Home, contentDescription = item.label)
                                    "categories" -> Icon(Icons.Default.List, contentDescription = item.label)
                                    "search" -> Icon(Icons.Default.Search, contentDescription = item.label)
                                    "favorites" -> Icon(Icons.Default.Favorite, contentDescription = item.label)
                                }
                            },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = BottomNavItem.Random.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(BottomNavItem.Random.route) {
                    RandomScreen()
                }

                composable(BottomNavItem.Categories.route) {
                    CategoriesTabScreen()
                }

                composable(BottomNavItem.Search.route) {
                    SearchScreen()
                }

                composable(BottomNavItem.Favorites.route) {
                    FavoritesScreen()
                }
            }
        }
    }
}

@Composable
fun CategoriesTabScreen() {
    val categoriesState = remember { mutableStateOf<List<String>>(emptyList()) }
    val errorState = remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            val response = NetworkManager.api.getCategories()

            categoriesState.value = response.drinks
                ?.mapNotNull { it.strCategory }
                ?.distinct()
                ?: emptyList()

        } catch (e: Exception) {
            errorState.value = e.message ?: "Unknown error"
            e.printStackTrace()
        }
    }

    CategoriesScreen(
        categories = categoriesState.value,
       // errorMessage = errorState.value
    )
}