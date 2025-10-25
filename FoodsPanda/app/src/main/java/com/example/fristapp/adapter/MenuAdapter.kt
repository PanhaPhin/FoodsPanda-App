package com.example.fristapp.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fristapp.R

class MenuAdapter(
    private val foodNames: MutableList<String>,
    private val foodImages: MutableList<Int>,
    private val foodPrices: MutableList<Double>
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    inner class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val foodImageView: ImageView = itemView.findViewById(R.id.foodImageView)
        val foodNameTextView: TextView = itemView.findViewById(R.id.foodNameTextView)
        val foodPriceTextView: TextView = itemView.findViewById(R.id.foodPriceTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.menu_item, parent, false)
        return MenuViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.foodNameTextView.text = foodNames[position]
        holder.foodImageView.setImageResource(foodImages[position])
        holder.foodPriceTextView.text = "$${foodPrices[position]}"
    }

    override fun getItemCount(): Int {
        return foodNames.size
    }
}
