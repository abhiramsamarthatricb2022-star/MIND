package com.farmfeed.pro.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.farmfeed.pro.databinding.FragmentIngredientSelectionBinding
import com.farmfeed.pro.ui.StepperViewModel
import com.farmfeed.pro.ui.adapters.IngredientAdapter

class IngredientSelectionFragment : Fragment() {
    private var _binding: FragmentIngredientSelectionBinding? = null
    private val binding get() = _binding!!
    private val viewModel: StepperViewModel by activityViewModels()
    private lateinit var adapter: IngredientAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentIngredientSelectionBinding.inflate(inflater, container, false)
        
        adapter = IngredientAdapter(viewModel.selectedAnimalType)
        binding.rvIngredients.layoutManager = LinearLayoutManager(context)
        binding.rvIngredients.adapter = adapter
        
        return binding.root
    }

    fun saveIngredientsToViewModel() {
        viewModel.setSelectedIngredients(adapter.getSelectedIngredients())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
