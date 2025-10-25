package com.example.fristapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fristapp.R
import com.example.fristapp.adapter.MenuAdapter
import com.example.fristapp.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {

    private lateinit var binding: FragmentSearchBinding
    private lateinit var adapter: MenuAdapter

    // Original full menu data
    private val originalMenuFoodName = listOf(
        "Burger", "Sandwich", "Momo", "Item", "Sandwich",
        "Momo", "Sandwich", "Momo", "Item", "Sandwich", "Momo"
    )

    private val originalMenuItemPrice = listOf(
        5.0, 6.0, 8.0, 9.0, 10.0,
        10.0, 6.0, 8.0, 9.0, 10.0, 10.0
    )

    private val originalMenuImage = listOf(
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

    // Filtered lists
    private val filteredMenuFoodName = mutableListOf<String>()
    private val filteredMenuItemPrice = mutableListOf<Double>()
    private val filteredMenuImage = mutableListOf<Int>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSearchBinding.inflate(inflater, container, false)

        setupRecyclerView()
        setupSearchView()
        loadAllItems() // Show all items initially

        return binding.root
    }

    private fun setupRecyclerView() {
        adapter = MenuAdapter(filteredMenuFoodName, filteredMenuImage, filteredMenuItemPrice)
        binding.menuSearchRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.menuSearchRecyclerView.adapter = adapter
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filterMenuItems(query)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterMenuItems(newText)
                return true
            }
        })
    }

    private fun filterMenuItems(query: String?) {
        filteredMenuFoodName.clear()
        filteredMenuItemPrice.clear()
        filteredMenuImage.clear()

        originalMenuFoodName.forEachIndexed { index, foodName ->
            if (query.isNullOrEmpty() || foodName.contains(query, ignoreCase = true)) {
                filteredMenuFoodName.add(foodName)
                filteredMenuItemPrice.add(originalMenuItemPrice[index])
                filteredMenuImage.add(originalMenuImage[index])
            }
        }

        adapter.notifyDataSetChanged()
    }

    private fun loadAllItems() {
        filteredMenuFoodName.clear()
        filteredMenuFoodName.addAll(originalMenuFoodName)

        filteredMenuItemPrice.clear()
        filteredMenuItemPrice.addAll(originalMenuItemPrice)

        filteredMenuImage.clear()
        filteredMenuImage.addAll(originalMenuImage)

        adapter.notifyDataSetChanged()
    }
}
