package hr.algebra.crypto.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import hr.algebra.crypto.databinding.ItemCoinBinding
import hr.algebra.crypto.model.Coin
import java.text.DecimalFormat

class CoinsAdapter(
    private var items: List<Coin>,
    private var favoriteNames: Set<String>,
    private var currency: String,
    private val onFavoriteClick: (Coin) -> Unit,
    private val onCoinClick: (Coin) -> Unit
) : RecyclerView.Adapter<CoinsAdapter.CoinViewHolder>() {

    inner class CoinViewHolder(val binding: ItemCoinBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CoinViewHolder {
        val binding = ItemCoinBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CoinViewHolder(binding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: CoinViewHolder, position: Int) {
        val coin = items[position]
        val df = DecimalFormat("#,##0.00")

        holder.binding.tvName.text = coin.name
        holder.binding.tvPrice.text = "${df.format(coin.currentPrice)} ${currency.uppercase()}"

        val change = coin.priceChangePercentage24h
        val arrow = if (change >= 0) "▲ " else "▼ "
        val colorRes = if (change >= 0) hr.algebra.crypto.R.color.crypto_green
        else hr.algebra.crypto.R.color.crypto_red

        holder.binding.tvChange.text = arrow + df.format(change) + "%"
        holder.binding.tvChange.setTextColor(
            ContextCompat.getColor(holder.itemView.context, colorRes)
        )

        val isFavorite = favoriteNames.contains(coin.name)
        holder.binding.ivFavorite.setImageResource(
            if (isFavorite) android.R.drawable.btn_star_big_on
            else android.R.drawable.btn_star_big_off
        )

        holder.binding.ivFavorite.setOnClickListener { onFavoriteClick(coin) }
        holder.itemView.setOnClickListener { onCoinClick(coin) }

        Picasso.get().load(coin.image).into(holder.binding.ivIcon)
    }

    override fun getItemCount() = items.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newItems: List<Coin>, newCurrency: String) {
        items = newItems
        currency = newCurrency
        notifyDataSetChanged()
    }

    fun updateFavorites(newFavoriteNames: Set<String>) {
        favoriteNames = newFavoriteNames
        notifyDataSetChanged()
    }
}
