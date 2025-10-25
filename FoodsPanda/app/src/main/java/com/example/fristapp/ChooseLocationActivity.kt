package com.example.fristapp

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fristapp.databinding.ActivityChooseLocationBinding

class ChooseLocationActivity : AppCompatActivity() {
    private val binding: ActivityChooseLocationBinding by lazy{
        ActivityChooseLocationBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        val locationList = arrayOf("Banteay Meanchey","Battambang","Kampong Cham","Kampong Chhnang","Kampong Speu","Kampot","Kandal",
        "Koh Kong","Kratie","Mondulkiri","Phnom Penh","Preah Vihear","Prey Veng","Pursat","Ratanakiri","Siem Reap",
            "Sihanoukville","Stung Treng","Svay Rieng","Takeo","Oddar Meanchey","Tbong Khmum","Kep","Pailin","Poipet")
        val adapter = ArrayAdapter(this,android.R.layout.simple_list_item_1,locationList)
        val autoCompleteTextView  = binding.listOfLocation
        autoCompleteTextView.setAdapter(adapter)


    }
}