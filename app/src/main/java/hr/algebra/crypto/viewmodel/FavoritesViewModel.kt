package hr.algebra.crypto.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import hr.algebra.crypto.model.Favorite
import hr.algebra.crypto.repository.FavoritesRepository


class FavoritesViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = FavoritesRepository(app)

    val favorites = MutableLiveData<List<Favorite>>()

    fun loadFavorites() {
        favorites.value = repo.getFavorites()
    }

    fun addFavorite(name: String, price: Double, image: String) {
        repo.addFavorite(name, price, image)
        loadFavorites()
    }

    fun removeFavorite(id: Int) {
        repo.removeFavorite(id)
        loadFavorites()
    }

    fun isFavorite(name: String): Boolean {
       return  repo.isFavoriteByName(name)
    }

    fun removeFavoriteByName(name: String) {
        repo.removeFavoriteByName(name)
        loadFavorites()
    }
}
