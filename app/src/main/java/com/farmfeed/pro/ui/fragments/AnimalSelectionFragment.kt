package com.farmfeed.pro.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.farmfeed.pro.R
import com.farmfeed.pro.data.model.AnimalType
import com.farmfeed.pro.databinding.FragmentAnimalSelectionBinding
import com.farmfeed.pro.ui.StepperActivity
import com.farmfeed.pro.ui.StepperViewModel
import com.farmfeed.pro.ui.adapters.AnimalAdapter

class AnimalSelectionFragment : Fragment() {
    private var _binding: FragmentAnimalSelectionBinding? = null
    private val binding get() = _binding!!
    private val viewModel: StepperViewModel by activityViewModels()
    private lateinit var animalAdapter: AnimalAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAnimalSelectionBinding.inflate(inflater, container, false)
        
        setupRecyclerView()
        
        return binding.root
    }

    private fun setupRecyclerView() {
        animalAdapter = AnimalAdapter { animal ->
            viewModel.selectedAnimalType = animal
            viewModel.weight = animal.defaultWeight
            
            // Update selection indicator
            animalAdapter.setSelected(animal)
            
            // Enable the "Continue" button in the Activity
            (activity as? StepperActivity)?.setNextEnabled(true)
        }

        binding.rvAnimals.apply {
            layoutManager = GridLayoutManager(context, 2)
            adapter = animalAdapter
            layoutAnimation = AnimationUtils.loadLayoutAnimation(context, R.anim.layout_animation_fall_down)
        }

        animalAdapter.submitList(AnimalType.values().toList())
        
        // Restore previous selection if any
        viewModel.selectedAnimalType?.let {
            animalAdapter.setSelected(it)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
