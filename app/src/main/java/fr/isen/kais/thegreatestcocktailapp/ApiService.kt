package fr.isen.kais.thegreatestcocktailapp

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("random.php")
    suspend fun getRandomCocktail(): DrinksResponse

    @GET("list.php")
    suspend fun getCategories(
        @Query("c") c: String = "list"
    ): DrinksResponse

    @GET("filter.php")
    suspend fun getDrinksByCategory(
        @Query("c") category: String
    ): DrinksResponse

    @GET("lookup.php")
    suspend fun getDrinkById(
        @Query("i") drinkId: String
    ): DrinksResponse

    @GET("search.php")
    suspend fun searchDrinksByName(
        @Query("s") name: String
    ): DrinksResponse
}