package com.farmfeed.pro.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.farmfeed.pro.PashuAaharApp
import com.farmfeed.pro.databinding.FragmentLivestockBinding
import com.farmfeed.pro.ui.adapters.ProfileAdapter
import kotlinx.coroutines.launch

class LivestockFragment : Fragment() {
    private var _binding: FragmentLivestockBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLivestockBinding.inflate(inflater, container, false)
        
        setupRecyclerView()
        observeProfiles()
        
        return binding.root
    }

    private fun setupRecyclerView() {
        binding.rvProfiles.layoutManager = LinearLayoutManager(context)
    }

    private fun observeProfiles() {
        val dao = (requireActivity().application as PashuAaharApp).database.animalProfileDao()
        viewLifecycleOwner.lifecycleScope.launch {
            dao.getAllProfiles().collect { profiles ->
                if (profiles.isEmpty()) {
                    binding.emptyState.visibility = View.VISIBLE
                    binding.rvProfiles.visibility = View.GONE
                } else {
                    binding.emptyState.visibility = View.GONE
                    binding.rvProfiles.visibility = View.VISIBLE
                    binding.rvProfiles.adapter = ProfileAdapter(
                        profiles = profiles,
                        onDelete = { profile ->
                            // Delete logic
                            viewLifecycleOwner.lifecycleScope.launch {
                                dao.deleteProfile(profile.id)
                                Toast.makeText(context, "${profile.name} removed", Toast.LENGTH_SHORT).show()
                            }
                        },
                        onUpdateHealth = { profile ->
                            // TODO: Implement health update logic
                            Toast.makeText(context, "Health details for ${profile.name}", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
