package hr.algebra.crypto.fragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.squareup.picasso.Picasso
import hr.algebra.crypto.databinding.FragmentCoinDetailsBinding
import hr.algebra.crypto.framework.formatNumber
import hr.algebra.crypto.model.Coin
import java.text.DecimalFormat

class CoinDetailsFragment : Fragment() {

    private var _binding: FragmentCoinDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCoinDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val coin = arguments?.getSerializable("coin") as? Coin ?: return
        val df = DecimalFormat("#,##0.00")

        // 🔥 Učitaj valutu iz SharedPreferences
        val prefs = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)
        val currency = prefs.getString("currency", "usd")?.uppercase() ?: "USD"

        binding.ivBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.tvName.text = coin.name

        // 🔥 Sve cijene sada koriste odabranu valutu
        binding.tvPrice.text = "${df.format(coin.currentPrice)} $currency"
        binding.tvPriceChange.text = "${df.format(coin.priceChangePercentage24h)} %"
        binding.tvMarketCap.text = "Market Cap: ${formatNumber(coin.marketCap)} $currency"
        binding.tvVolume.text = "Volume: ${formatNumber(coin.totalVolume)} $currency"
        binding.tvHighLow.text =
            "24h High / Low: ${formatNumber(coin.high24h)} $currency / ${formatNumber(coin.low24h)} $currency"
        binding.tvSupply.text =
            "Supply: ${formatNumber(coin.circulatingSupply)} / ${formatNumber(coin.totalSupply)}"

        Picasso.get().load(coin.image).into(binding.ivIcon)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
