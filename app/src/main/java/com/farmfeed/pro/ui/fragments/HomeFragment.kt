package com.farmfeed.pro.ui.fragments

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableStringBuilder
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.farmfeed.pro.PashuAaharApp
import com.farmfeed.pro.R
import com.farmfeed.pro.databinding.FragmentHomeBinding
import com.farmfeed.pro.ui.MainActivity
import com.farmfeed.pro.ui.StepperActivity
import kotlinx.coroutines.launch
import java.util.Locale

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        
        setupTricolorProfile()
        setupClickListeners()
        observeDashboardData()
        
        return binding.root
    }

    private fun setupTricolorProfile() {
        val sharedPref = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        val username = sharedPref.getString("user_name", "User Name") ?: "User Name"
        
        val spannable = SpannableStringBuilder(username)
        val splitIndex = if (username.contains(" ")) username.indexOf(" ") else username.length / 2
        
        if (splitIndex > 0) {
            spannable.setSpan(ForegroundColorSpan(Color.parseColor("#FF9933")), 0, splitIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
            spannable.setSpan(ForegroundColorSpan(Color.parseColor("#138808")), splitIndex, username.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        } else {
             spannable.setSpan(ForegroundColorSpan(Color.parseColor("#138808")), 0, username.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        
        binding.txtProfileName.text = spannable
        binding.txtWelcome.text = "Jai Hind,"
    }

    private fun observeDashboardData() {
        val dao = (requireActivity().application as PashuAaharApp).database.animalProfileDao()
        viewLifecycleOwner.lifecycleScope.launch {
            dao.getAllProfiles().collect { profiles ->
                // Update Milk Yield Card
                val totalMilk = profiles.sumOf { it.milkYield.toDouble() }
                binding.txtTotalMilkValue.text = String.format(Locale.US, "%.1fL Total", totalMilk)
                
                // Update Health Card
                val needsCheckup = profiles.count { it.healthStatus == "Need Checkup" }
                binding.txtHealthStatusSummary.text = if (needsCheckup > 0) String.format(Locale.US, "%d Due", needsCheckup) else "All Healthy"
            }
        }
    }

    private fun setupClickListeners() {
        binding.imgProfile.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_profile)
        }

        binding.btnAddCattle.setOnClickListener {
            startActivity(Intent(requireContext(), StepperActivity::class.java))
        }

        binding.btnMilkYield.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_livestock)
        }

        binding.btnMarket.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_market)
        }

        binding.btnHealth.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_livestock)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
