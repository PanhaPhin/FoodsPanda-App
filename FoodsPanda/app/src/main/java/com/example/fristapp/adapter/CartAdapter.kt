package com.example.fristapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fristapp.databinding.CartItemBinding

class CartAdapter (private val cartItems: MutableList<String>, private val cartItemPrice: MutableList<String>, private var cartImage: ArrayList<Int>): RecyclerView.Adapter<CartAdapter.CartViewHolder>() {
    private val  itemQuantities = IntArray(cartItems.size){1}

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CartViewHolder {
        val binding = CartItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CartViewHolder,
        position: Int
    ) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = cartItems.size

    inner class CartViewHolder (private val binding: CartItemBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(position: Int){
            binding.apply {
                val quantity = itemQuantities[position]
                cartFoodName.text= cartItems[position]
                cartitemPrice.text= cartItemPrice[position]
                cartImage.setImageResource(this@CartAdapter.cartImage[position])
                cartItemQuantity.text= quantity.toString()

                minusButton.setOnClickListener{
                    deceaseQuantity(position)

                }
                plusButton.setOnClickListener {
                    increaseQuantity(position)

                }
                binding.deleteButton.setOnClickListener {
                    val itemPosition = adapterPosition
                    if (itemPosition != RecyclerView.NO_POSITION) {
                        deleteItem(itemPosition) // Is this called?
                    }
                }


            }

        }
        private fun increaseQuantity(position: Int) {
            if(itemQuantities[position]<10){
                itemQuantities[position]++
                binding.cartItemQuantity.text=itemQuantities[position].toString()
            }

        }
        private fun deceaseQuantity(position: Int){
            if (itemQuantities[position]>1){
                itemQuantities[position]--
                binding.cartItemQuantity.text = itemQuantities[position].toString()
            }
        }
        private fun deleteItem(position: Int) {
            cartItems.removeAt(position)
            cartItemPrice.removeAt(position)
            cartImage.removeAt(position)  // Corrected line
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, cartItems.size)
        }



    }
}



