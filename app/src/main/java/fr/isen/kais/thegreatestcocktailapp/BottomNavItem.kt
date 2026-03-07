package fr.isen.kais.thegreatestcocktailapp

sealed class BottomNavItem(val route: String, val label: String) {
    data object Random : BottomNavItem("random", "Random")
    data object Categories : BottomNavItem("categories", "Categories")
    data object Search : BottomNavItem("search", "Search")
    data object Favorites : BottomNavItem("favorites", "Favorites")
}