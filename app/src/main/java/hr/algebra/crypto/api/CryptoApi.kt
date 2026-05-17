package hr.algebra.crypto.api

import hr.algebra.crypto.model.Coin
import retrofit2.http.GET
import retrofit2.http.Query

interface CryptoApi {
    @GET("coins/markets")
    suspend fun getCoins( @Query("vs_currency") currency: String
    ): List<Coin>
}