package com.farmfeed.pro.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.farmfeed.pro.R
import com.farmfeed.pro.databinding.ActivityMainBinding
import com.farmfeed.pro.ui.fragments.HomeFragment
import com.farmfeed.pro.ui.fragments.LivestockFragment
import com.farmfeed.pro.ui.fragments.MarketFragment
import com.farmfeed.pro.ui.fragments.ProfileFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            loadFragment(HomeFragment(), R.id.nav_home)
        }

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        binding.bottomNav.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_home -> HomeFragment()
                R.id.nav_livestock -> LivestockFragment()
                R.id.nav_market -> MarketFragment()
                R.id.nav_profile -> ProfileFragment()
                else -> HomeFragment()
            }
            loadFragment(fragment, item.itemId)
            true
        }
    }

    fun navigateToTab(itemId: Int) {
        binding.bottomNav.selectedItemId = itemId
    }

    private fun loadFragment(fragment: Fragment, itemId: Int) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.mainFragmentContainer, fragment)
            .commit()
    }
}
