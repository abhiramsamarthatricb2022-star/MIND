package com.farmfeed.pro.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.farmfeed.pro.databinding.FragmentProductionDetailsBinding
import com.farmfeed.pro.ui.StepperViewModel

class ProductionDetailsFragment : Fragment() {
    private var _binding: FragmentProductionDetailsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: StepperViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProductionDetailsBinding.inflate(inflater, container, false)
        
        setupWeightSlider()
        
        // Restore/Set state
        binding.etAnimalName.setText(viewModel.profileName)
        
        binding.sliderMilk.value = viewModel.milkYield
        binding.txtMilkValue.text = "${viewModel.milkYield.toInt()} Liters"

        // Listeners
        binding.etAnimalName.addTextChangedListener {
            viewModel.profileName = it.toString()
        }

        binding.sliderWeight.addOnChangeListener { _, value, _ ->
            viewModel.weight = value
            updateWeightText(value)
        }
        
        binding.sliderMilk.addOnChangeListener { _, value, _ ->
            viewModel.milkYield = value
            binding.txtMilkValue.text = "${value.toInt()} Liters"
        }
        
        return binding.root
    }

    private fun setupWeightSlider() {
        val type = viewModel.selectedAnimalType ?: return
        
        binding.sliderWeight.apply {
            valueFrom = type.minWeight
            valueTo = type.maxWeight
            // Use saved weight if it's within range, otherwise use default
            value = if (viewModel.weight in type.minWeight..type.maxWeight) {
                viewModel.weight
            } else {
                type.defaultWeight
            }
            // For small animals, allow smaller steps
            stepSize = if (type.maxWeight <= 20f) 0.1f else 1.0f
        }
        
        viewModel.weight = binding.sliderWeight.value
        updateWeightText(viewModel.weight)
    }

    private fun updateWeightText(weight: Float) {
        val type = viewModel.selectedAnimalType
        if (type != null && type.maxWeight <= 20f) {
            binding.txtWeightValue.text = "%.1f kg".format(weight)
        } else {
            binding.txtWeightValue.text = "${weight.toInt()} kg"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
