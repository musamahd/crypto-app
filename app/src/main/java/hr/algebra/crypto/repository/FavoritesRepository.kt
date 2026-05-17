package hr.algebra.crypto.repository

import android.content.ContentValues
import android.content.Context
import hr.algebra.crypto.db.FavoritesDbHelper
import hr.algebra.crypto.model.Favorite

class FavoritesRepository(context: Context) {

    private val db = FavoritesDbHelper(context).writableDatabase

    fun addFavorite(name: String, price: Double, image: String) {
        val values = ContentValues().apply {
            put("name", name)
            put("price", price)
            put("image", image)
        }
        db.insert("favorites", null, values)
    }

    fun removeFavorite(id: Int) {
        db.delete("favorites", "id = ?", arrayOf(id.toString()))
    }

    fun getFavorites(): List<Favorite> {
        val list = mutableListOf<Favorite>()
        val cursor = db.rawQuery("SELECT * FROM favorites", null)

        while (cursor.moveToNext()) {
            list.add(
                Favorite(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    price = cursor.getDouble(cursor.getColumnIndexOrThrow("price")),
                    image = cursor.getString(cursor.getColumnIndexOrThrow("image"))
                )
            )
        }

        cursor.close()
        return list
    }
    fun isFavoriteByName(name: String): Boolean {
        val cursor = db.rawQuery(
            "SELECT COUNT(*) FROM favorites WHERE name = ?",
            arrayOf(name)
        )
        var count = 0
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0)
        }
        cursor.close()
        return count > 0
    }
    fun removeFavoriteByName(name: String) {
        db.delete("favorites", "name = ?", arrayOf(name))
    }
}
