package com.example.fristapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fristapp.databinding.BuyAgainItemBinding

class BuyAgainAdapter(
    private val buyAgainFoodName: ArrayList<String>,
    private val buyAgainFoodPrice: ArrayList<String>,
    private val buyAgainFoodImage: ArrayList<Int>
) : RecyclerView.Adapter<BuyAgainAdapter.BuyagainViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BuyagainViewHolder {
        val binding = BuyAgainItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BuyagainViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BuyagainViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int {
        return buyAgainFoodName.size
    }

    inner class BuyagainViewHolder(private val binding: BuyAgainItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            binding.textName.text = buyAgainFoodName[position]
            binding.buyAgainFoodPrice.text = buyAgainFoodPrice[position]
            binding.buyAgainFoodImage.setImageResource(buyAgainFoodImage[position])

            // Optional: Handle button click
            binding.buyAgainFoodName.setOnClickListener {
                // Add your click handling logic here
                // Example: Toast.makeText(binding.root.context, "Buying again: ${buyAgainFoodName[position]}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
