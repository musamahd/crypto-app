package hr.algebra.crypto.fragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import hr.algebra.crypto.adapter.FavoritesAdapter
import hr.algebra.crypto.databinding.FragmentFavoritesBinding
import hr.algebra.crypto.viewmodel.FavoritesViewModel

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoritesViewModel by viewModels()
    private lateinit var favoritesAdapter: FavoritesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)
        val currency = prefs.getString("currency", "usd") ?: "usd"

        favoritesAdapter = FavoritesAdapter(
            emptyList(),
            currency
        ) { favorite ->
            viewModel.removeFavorite(favorite.id)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = favoritesAdapter

        viewModel.favorites.observe(viewLifecycleOwner) { list ->
            val newCurrency = prefs.getString("currency", "usd") ?: "usd"
            favoritesAdapter.updateData(list, newCurrency)
        }

        viewModel.loadFavorites()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
