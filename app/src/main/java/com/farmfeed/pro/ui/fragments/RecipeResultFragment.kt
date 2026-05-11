package com.farmfeed.pro.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.farmfeed.pro.PashuAaharApp
import com.farmfeed.pro.databinding.FragmentRecipeResultBinding
import com.farmfeed.pro.ui.StepperViewModel
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import java.text.NumberFormat
import java.util.Locale

class RecipeResultFragment : Fragment() {
    private var _binding: FragmentRecipeResultBinding? = null
    private val binding get() = _binding!!
    private val viewModel: StepperViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRecipeResultBinding.inflate(inflater, container, false)
        
        val result = viewModel.calculateResult()
        if (result != null) {
            updateUI(result)
        }

        binding.btnDownload.text = "Save to My Livestock"
        binding.btnDownload.setOnClickListener {
            val dao = (requireActivity().application as PashuAaharApp).database.animalProfileDao()
            viewModel.saveProfile(dao)
            Toast.makeText(requireContext(), "Profile saved successfully!", Toast.LENGTH_SHORT).show()
            requireActivity().finish()
        }
        
        return binding.root
    }

    private fun updateUI(result: com.farmfeed.pro.data.model.FeedRecipeResult) {
        val formatter = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
        binding.txtSavings.text = formatter.format(result.monthlySavings.toInt())

        val entries = result.ingredientsMap.map { (name, quantity) ->
            PieEntry(quantity, name)
        }

        val dataSet = PieDataSet(entries, "")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()
        dataSet.valueTextSize = 14f
        
        val data = PieData(dataSet)
        binding.pieChart.apply {
            this.data = data
            description.isEnabled = false
            centerText = "Ingredients\n(kg/day)"
            setCenterTextSize(16f)
            animateY(1000)
            invalidate()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
