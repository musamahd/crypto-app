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
import hr.algebra.crypto.databinding.FragmentCoinsBinding
import hr.algebra.crypto.model.Coin
import hr.algebra.crypto.viewmodel.CoinsViewModel
import hr.algebra.crypto.viewmodel.FavoritesViewModel

class CoinsFragment : Fragment() {

    private var _binding: FragmentCoinsBinding? = null
    private val binding get() = _binding!!

    private val favoritesViewModel: FavoritesViewModel by viewModels()
    private val viewModel: CoinsViewModel by activityViewModels()

    private lateinit var coinsAdapter: CoinsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCoinsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)
        val currency = prefs.getString("currency", "usd") ?: "usd"

        coinsAdapter = CoinsAdapter(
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
                findNavController().navigate(
                    R.id.action_menuItems_to_coinDetailsFragment,
                    bundle
                )
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = coinsAdapter

        viewModel.coins.observe(viewLifecycleOwner) { list ->
            val newCurrency = prefs.getString("currency", "usd") ?: "usd"
            coinsAdapter.updateData(list, newCurrency)
            binding.progressBar.visibility = View.GONE
        }

        favoritesViewModel.favorites.observe(viewLifecycleOwner) { favList ->
            coinsAdapter.updateFavorites(favList.map { it.name }.toSet())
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
