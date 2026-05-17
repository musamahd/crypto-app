package hr.algebra.crypto

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.GravityCompat
import androidx.navigation.findNavController
import hr.algebra.crypto.databinding.ActivityHostBinding
import hr.algebra.crypto.framework.screenSetup

class HostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleTransition()
        binding = ActivityHostBinding.inflate(layoutInflater)
        enableEdgeToEdge()

        setContentView(binding.root)

        initHamburgerMenu()

        binding.root.post {
            initNavigation()
        }
        screenSetup()

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.host_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            android.R.id.home -> {
                toggleDrawer()
                return true
            }
            R.id.miExit -> {
                exitApp()
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun exitApp() {
        AlertDialog.Builder(this).apply {
            setTitle(R.string.exit)
            setMessage(getString(R.string.really))
            setIcon(R.drawable.exit)
            setNegativeButton(getString(R.string.cancel), null)
            setPositiveButton("OK") { _, _ -> finish() }
            show()
        }
    }

    private fun toggleDrawer() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawers()
        } else {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }
    }

    private fun initHamburgerMenu() {
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_menu)
    }

    private fun initNavigation() {
        val navController = findNavController(R.id.navController)

        fun navigateTo(destination: Int) {
            navController.popBackStack(destination, true)
            navController.navigate(destination)
        }

        binding.navView.setNavigationItemSelectedListener { item ->

            for (i in 0 until binding.navView.menu.size()) {
                binding.navView.menu.getItem(i).isChecked = false
            }

            item.isChecked = true

            when (item.itemId) {
                R.id.menuItems     -> navigateTo(R.id.menuItems)
                R.id.menuFavorites -> navigateTo(R.id.menuFavorites)
                R.id.menuPortfolio -> navigateTo(R.id.menuPortfolio)
                R.id.menuSettings  -> navigateTo(R.id.menuSettings)
                R.id.menuAbout     -> navigateTo(R.id.menuAbout)
                R.id.nav_winners   -> navigateTo(R.id.nav_winners)
                R.id.nav_losers    -> navigateTo(R.id.nav_losers)
            }

            binding.drawerLayout.closeDrawers()
            true
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return findNavController(R.id.navController).navigateUp() || super.onSupportNavigateUp()
    }

    private fun handleTransition() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(
                OVERRIDE_TRANSITION_OPEN,
                android.R.anim.fade_in,
                android.R.anim.fade_out
            )
        } else {
            @Suppress("DEPRECATION")
            overridePendingTransition(
                android.R.anim.fade_in,
                android.R.anim.fade_out,
            )
        }
    }
}
