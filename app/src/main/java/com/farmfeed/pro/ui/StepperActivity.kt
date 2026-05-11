package com.farmfeed.pro.ui

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.farmfeed.pro.databinding.ActivityStepperBinding

class StepperActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStepperBinding
    val viewModel: StepperViewModel by viewModels()
    private var currentStep = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStepperBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Handle physical back button
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                handleBack()
            }
        })

        showFragment(1)
        updateUI()

        binding.btnNext.setOnClickListener {
            if (currentStep < 4) {
                // Before moving from step 3 (Ingredients), save them
                if (currentStep == 3) {
                    val fragment = supportFragmentManager.findFragmentById(binding.fragmentContainer.id)
                    if (fragment is com.farmfeed.pro.ui.fragments.IngredientSelectionFragment) {
                        fragment.saveIngredientsToViewModel()
                    }
                }

                currentStep++
                showFragment(currentStep)
                updateUI()
            } else {
                finish()
            }
        }

        // Handle both the bottom back button and the header back button
        binding.btnBack.setOnClickListener { handleBack() }
        binding.btnBackHeader.setOnClickListener { handleBack() }
    }

    fun setNextEnabled(enabled: Boolean) {
        binding.btnNext.isEnabled = enabled
        binding.btnNext.alpha = if (enabled) 1.0f else 0.5f
    }

    private fun handleBack() {
        if (currentStep > 1) {
            currentStep--
            showFragment(currentStep)
            updateUI()
        } else {
            // If on first step, exit the activity
            finish()
        }
    }

    private fun showFragment(step: Int) {
        val fragment = when(step) {
            1 -> com.farmfeed.pro.ui.fragments.AnimalSelectionFragment()
            2 -> com.farmfeed.pro.ui.fragments.ProductionDetailsFragment()
            3 -> com.farmfeed.pro.ui.fragments.IngredientSelectionFragment()
            else -> com.farmfeed.pro.ui.fragments.RecipeResultFragment()
        }
        
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
            .commit()
    }

    private fun updateUI() {
        binding.progressBar.progress = currentStep * 25
        binding.txtStepTitle.text = when(currentStep) {
            1 -> "Select Animal"
            2 -> "Production Data"
            3 -> "Local Ingredients"
            else -> "Balanced Recipe"
        }
        
        // Hide bottom back button on first step
        binding.btnBack.visibility = if (currentStep == 1) View.INVISIBLE else View.VISIBLE
        
        // Disable "Continue" on first step if no animal is selected
        if (currentStep == 1) {
            setNextEnabled(viewModel.selectedAnimalType != null)
        } else {
            setNextEnabled(true)
        }
    }
}
