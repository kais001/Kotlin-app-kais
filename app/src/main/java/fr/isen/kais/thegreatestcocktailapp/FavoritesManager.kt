package fr.isen.kais.thegreatestcocktailapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object FavoritesManager {
    private const val PREFS_NAME = "cocktail_prefs"
    private const val KEY_FAVORITES = "favorite_ids"

    fun getFavoriteIds(context: Context): MutableSet<String> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_FAVORITES, "[]") ?: "[]"
        val type = object : TypeToken<List<String>>() {}.type
        val list: List<String> = Gson().fromJson(json, type)
        return list.toMutableSet()
    }

    fun isFavorite(context: Context, id: String): Boolean {
        return getFavoriteIds(context).contains(id)
    }

    fun toggleFavorite(context: Context, id: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val favorites = getFavoriteIds(context)

        if (favorites.contains(id)) {
            favorites.remove(id)
        } else {
            favorites.add(id)
        }

        prefs.edit()
            .putString(KEY_FAVORITES, Gson().toJson(favorites.toList()))
            .apply()
    }
}