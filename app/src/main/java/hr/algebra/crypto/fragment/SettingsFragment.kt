package hr.algebra.crypto.fragment

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import hr.algebra.crypto.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val prefs by lazy {
        requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupThemeSwitch()
        setupCurrencySelector()
        setupRefreshInterval()
    }

    private fun setupThemeSwitch() {
        val isDark = prefs.getBoolean("dark_mode", false)
        binding.switchTheme.isChecked = isDark

        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            val mode = if (isChecked) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO

            AppCompatDelegate.setDefaultNightMode(mode)
            prefs.edit().putBoolean("dark_mode", isChecked).apply()
        }
    }

    private fun setupCurrencySelector() {
        val saved = prefs.getString("currency", "usd")

        when (saved) {
            "usd" -> binding.currencyGroup.check(binding.rbUsd.id)
            "eur" -> binding.currencyGroup.check(binding.rbEur.id)
            "gbp" -> binding.currencyGroup.check(binding.rbGbp.id)
        }

        binding.currencyGroup.setOnCheckedChangeListener { _, checkedId ->
            val currency = when (checkedId) {
                binding.rbUsd.id -> "usd"
                binding.rbEur.id -> "eur"
                binding.rbGbp.id -> "gbp"
                else -> "usd"
            }
            prefs.edit().putString("currency", currency).apply()


            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupRefreshInterval() {
        val saved = prefs.getInt("refresh_interval", 30)
        binding.refreshSeekbar.progress = saved
        binding.tvIntervalValue.text = "${saved}s"

        binding.refreshSeekbar.setOnSeekBarChangeListener(object :
            android.widget.SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: android.widget.SeekBar?, value: Int, fromUser: Boolean) {
                binding.tvIntervalValue.text = "${value}s"
                prefs.edit().putInt("refresh_interval", value).apply()
            }

            override fun onStartTrackingTouch(seekBar: android.widget.SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: android.widget.SeekBar?) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
