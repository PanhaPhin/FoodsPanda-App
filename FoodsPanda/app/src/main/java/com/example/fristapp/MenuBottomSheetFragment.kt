package com.example.fristapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fristapp.R
import com.example.fristapp.adapter.MenuAdapter
import com.example.fristapp.databinding.FragmentMenuBootomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class MenuBottomSheetFragment : BottomSheetDialogFragment() {

    private lateinit var binding: FragmentMenuBootomSheetBinding
    private lateinit var adapter: MenuAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMenuBootomSheetBinding.inflate(inflater, container, false)

        setupRecyclerView()
        setupBackButton()

        return binding.root
    }

    private fun setupRecyclerView() {
        val menuFoodName = listOf(
            "Burger", "Sandwich", "Momo", "Item", "Sandwich",
            "Momo", "Sandwich", "Momo", "Item", "Sandwich", "Momo"
        )

        val menuItemPrice = listOf(
            5.0, 6.0, 8.0, 9.0, 10.0,
            10.0, 6.0, 8.0, 9.0, 10.0, 10.0
        )

        val menuImage = listOf(
            R.drawable.menu1,
            R.drawable.menu2,
            R.drawable.menu3,
            R.drawable.menu4,
            R.drawable.menu5,
            R.drawable.menu6,
            R.drawable.menu2,
            R.drawable.menu3,
            R.drawable.menu4,
            R.drawable.menu5,
            R.drawable.menu6
        )

        adapter = MenuAdapter(
            menuFoodName.toMutableList(),
            menuImage.toMutableList(),
            menuItemPrice.toMutableList()
        )

        binding.menuRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.menuRecyclerView.adapter = adapter
    }

    private fun setupBackButton() {
        binding.buttonBack.setOnClickListener {
            dismiss() // Closes the bottom sheet
        }
    }

    companion object {
        fun newInstance(): MenuBottomSheetFragment {
            return MenuBottomSheetFragment()
        }
    }
}
