package com.group2.trackly

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.group2.trackly.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    binding.tvHeaderTitle.text = "Dashboard"
                    binding.tvSubtitle.visibility = View.VISIBLE
                    binding.cardSummary.visibility = View.VISIBLE
                    binding.tvSectionTitle.visibility = View.VISIBLE
                    true
                }
                R.id.nav_schedule -> {
                    binding.tvHeaderTitle.text = "Today's Schedule"
                    binding.tvSubtitle.visibility = View.GONE
                    binding.cardSummary.visibility = View.GONE
                    binding.tvSectionTitle.visibility = View.GONE
                    true
                }
                else -> false
            }
        }
    }
}