package com.farmfeed.pro.ui.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.farmfeed.pro.databinding.FragmentProfileBinding
import com.farmfeed.pro.ui.LoginActivity

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        
        setupProfileData()
        
        binding.btnLogout.setOnClickListener {
            val sharedPref = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
            sharedPref.edit().clear().apply()
            
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
        
        return binding.root
    }

    private fun setupProfileData() {
        val sharedPref = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        val name = sharedPref.getString("user_name", "User Name") ?: "User Name"
        val userId = sharedPref.getString("user_id", "Not available") ?: "Not available"
        
        binding.txtProfileNameLarge.text = name
        binding.txtUserIdentifier.text = userId
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
