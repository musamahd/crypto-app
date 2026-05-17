package hr.algebra.crypto.fragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import hr.algebra.crypto.R
import hr.algebra.crypto.adapter.CoinsAdapter
import hr.algebra.crypto.databinding.FragmentLosersBinding
import hr.algebra.crypto.viewmodel.CoinsViewModel
import hr.algebra.crypto.viewmodel.FavoritesViewModel

class LosersFragment : Fragment() {

    private var _binding: FragmentLosersBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CoinsViewModel by activityViewModels()
    private val favoritesViewModel: FavoritesViewModel by viewModels()

    private lateinit var adapter: CoinsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLosersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)
        val currency = prefs.getString("currency", "usd") ?: "usd"

        adapter = CoinsAdapter(
            emptyList(),
            emptySet(),
            currency,
            onFavoriteClick = { coin ->
                val isFav = favoritesViewModel.isFavorite(coin.name)
                if (isFav) favoritesViewModel.removeFavoriteByName(coin.name)
                else favoritesViewModel.addFavorite(coin.name, coin.currentPrice, coin.image)
            },
            onCoinClick = { coin ->
                val bundle = Bundle().apply { putSerializable("coin", coin) }
                findNavController().navigate(R.id.coinDetailsFragment, bundle)
            }
        )

        binding.losersRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.losersRecycler.adapter = adapter

        viewModel.coins.observe(viewLifecycleOwner) { list ->
            val prefsNow = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)
            val currencyNow = prefsNow.getString("currency", "usd") ?: "usd"

            val losers = list.sortedBy { it.priceChangePercentage24h }.take(10)
            adapter.updateData(losers, currencyNow)
        }

        favoritesViewModel.favorites.observe(viewLifecycleOwner) { favList ->
            adapter.updateFavorites(favList.map { it.name }.toSet())
        }

        favoritesViewModel.loadFavorites()
    }

    override fun onResume() {
        super.onResume()
        val prefs = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)
        val currency = prefs.getString("currency", "usd") ?: "usd"
        viewModel.loadCoins(currency)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
