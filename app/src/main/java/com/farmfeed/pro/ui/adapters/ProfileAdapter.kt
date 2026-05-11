package com.farmfeed.pro.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.farmfeed.pro.R
import com.farmfeed.pro.data.model.AnimalProfile
import com.farmfeed.pro.databinding.ItemProfileBinding

class ProfileAdapter(
    private val profiles: List<AnimalProfile>,
    private val onDelete: (AnimalProfile) -> Unit,
    private val onUpdateHealth: (AnimalProfile) -> Unit
) : RecyclerView.Adapter<ProfileAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemProfileBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProfileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val profile = profiles[position]
        with(holder.binding) {
            txtProfileName.text = profile.name
            txtProfileDetails.text = "${profile.type.displayName} • ${profile.weight.toInt()} kg • ${profile.milkYield.toInt()}L/day"
            txtAnimalIcon.text = profile.type.icon
            
            // Health Section binding
            chipHealthStatus.text = profile.healthStatus
            txtNextCheckup.text = profile.nextCheckupDate
            
            // Dynamic styling for health status
            val context = holder.itemView.context
            when (profile.healthStatus.lowercase()) {
                "healthy" -> {
                    chipHealthStatus.setChipBackgroundColorResource(R.color.soft_green_gradient_start)
                    chipHealthStatus.setTextColor(context.getColor(R.color.indian_green))
                    chipHealthStatus.setChipIconResource(android.R.drawable.presence_online)
                }
                "under treatment" -> {
                    chipHealthStatus.setChipBackgroundColorResource(android.R.color.holo_orange_light)
                    chipHealthStatus.setTextColor(context.getColor(R.color.black))
                    chipHealthStatus.setChipIconResource(android.R.drawable.ic_dialog_info)
                }
                else -> {
                    chipHealthStatus.setChipBackgroundColorResource(android.R.color.darker_gray)
                    chipHealthStatus.setTextColor(context.getColor(R.color.white))
                    chipHealthStatus.setChipIconResource(android.R.drawable.ic_dialog_alert)
                }
            }
            
            btnDelete.setOnClickListener {
                onDelete(profile)
            }
            
            btnHealthDetails.setOnClickListener {
                onUpdateHealth(profile)
            }
        }
    }

    override fun getItemCount() = profiles.size
}
