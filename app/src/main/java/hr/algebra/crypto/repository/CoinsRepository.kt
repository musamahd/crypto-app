package hr.algebra.crypto.repository

import hr.algebra.crypto.model.Coin
import hr.algebra.crypto.api.RetrofitInstance

class CoinsRepository {

    suspend fun fetchCoins(currency: String): List<Coin> {
        return RetrofitInstance.api.getCoins(currency)
    }


}
