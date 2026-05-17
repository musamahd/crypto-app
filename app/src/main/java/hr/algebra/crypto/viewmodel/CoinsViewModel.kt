package hr.algebra.crypto.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import hr.algebra.crypto.model.Coin
import hr.algebra.crypto.repository.CoinsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CoinsViewModel : ViewModel() {

    private val repository = CoinsRepository()

    private val _coins = MutableLiveData<List<Coin>>()
    val coins: LiveData<List<Coin>> get() = _coins

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> get() = _loading

    fun loadCoins(currency: String) {
        _loading.value = true

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = repository.fetchCoins(currency)
                _coins.postValue(result)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.postValue(false)
            }
        }
    }



}
