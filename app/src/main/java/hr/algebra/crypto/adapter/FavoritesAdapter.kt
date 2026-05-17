package hr.algebra.crypto.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import hr.algebra.crypto.databinding.ItemFavoriteBinding
import hr.algebra.crypto.model.Favorite
import java.text.DecimalFormat

class FavoritesAdapter(
    private var items: List<Favorite>,
    private var currency: String,
    private val onRemoveClick: (Favorite) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.FavViewHolder>() {

    inner class FavViewHolder(val binding: ItemFavoriteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavViewHolder {
        val binding = ItemFavoriteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FavViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavViewHolder, position: Int) {
        val item = items[position]
        val df = DecimalFormat("#,##0.00")

        holder.binding.tvSymbol.text = item.name
        holder.binding.tvPrice.text = "${df.format(item.price)} ${currency.uppercase()}"

        Picasso.get().load(item.image).into(holder.binding.ivIcon)

        holder.binding.ivRemove.setOnClickListener {
            onRemoveClick(item)
        }
    }

    override fun getItemCount() = items.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newItems: List<Favorite>, newCurrency: String) {
        items = newItems
        currency = newCurrency
        notifyDataSetChanged()
    }
}
