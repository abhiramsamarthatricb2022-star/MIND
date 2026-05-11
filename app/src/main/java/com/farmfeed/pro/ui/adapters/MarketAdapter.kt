package com.farmfeed.pro.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.farmfeed.pro.databinding.ItemMarketPriceBinding

data class MarketPrice(val name: String, val icon: String, val price: String, val trend: String, val location: String)

class MarketAdapter : RecyclerView.Adapter<MarketAdapter.ViewHolder>() {

    private val prices = listOf(
        MarketPrice("Maize", "🌽", "₹ 22.50", "+2.4% ▲", "Bengaluru Market"),
        MarketPrice("Cottonseed", "🌿", "₹ 34.20", "-1.2% ▼", "Davangere Market"),
        MarketPrice("Wheat Bran", "🌾", "₹ 25.80", "+0.5% ▲", "Hubli Market"),
        MarketPrice("Soybean", "🫘", "₹ 45.10", "+4.2% ▲", "Shimoga Market"),
        MarketPrice("Mustard", "🌼", "₹ 31.00", "0.0% —", "Belagavi Market")
    )

    class ViewHolder(val binding: ItemMarketPriceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMarketPriceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = prices[position]
        with(holder.binding) {
            txtGrainName.text = item.name
            txtGrainIcon.text = item.icon
            txtPrice.text = item.price
            txtTrend.text = item.trend
            txtMarketLocation.text = item.location
            
            // Color trend
            if (item.trend.contains("▲")) {
                txtTrend.setTextColor(android.graphics.Color.parseColor("#138808"))
            } else if (item.trend.contains("▼")) {
                txtTrend.setTextColor(android.graphics.Color.parseColor("#FF5252"))
            }
        }
    }

    override fun getItemCount() = prices.size
}
