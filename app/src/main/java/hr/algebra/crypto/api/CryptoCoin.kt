package hr.algebra.crypto.api

import com.google.gson.annotations.SerializedName

data class CryptoCoin(
    @SerializedName("id") val id : String,
    @SerializedName("symbol") val symbol : String,
    @SerializedName("name") val name : String,
    @SerializedName("image") val image : String,
    @SerializedName("current_price") val current_price : Int,
    @SerializedName("market_cap") val market_cap : Int,
    @SerializedName("market_cap_rank") val market_cap_rank : Int,
    @SerializedName("fully_diluted_valuation") val fully_diluted_valuation : Int,
    @SerializedName("total_volume") val total_volume : Int,
    @SerializedName("high_24h") val high_24h : Int,
    @SerializedName("low_24h") val low_24h : Int,
    @SerializedName("price_change_24h") val price_change_24h : Double,
    @SerializedName("price_change_percentage_24h") val price_change_percentage_24h : Double,
    @SerializedName("market_cap_change_24h") val market_cap_change_24h : Int,
    @SerializedName("market_cap_change_percentage_24h") val market_cap_change_percentage_24h : Double,
    @SerializedName("circulating_supply") val circulating_supply : Int,
    @SerializedName("total_supply") val total_supply : Int,
    @SerializedName("max_supply") val max_supply : Int,
    @SerializedName("ath") val ath : Int,
    @SerializedName("ath_change_percentage") val ath_change_percentage : Double,
    @SerializedName("ath_date") val ath_date : String,
    @SerializedName("atl") val atl : Double,
    @SerializedName("atl_change_percentage") val atl_change_percentage : Double,
    @SerializedName("atl_date") val atl_date : String,
    @SerializedName("roi") val roi : String,
    @SerializedName("last_updated") val last_updated : String
)
