package com.group2.trackly

import android.os.Bundle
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
                    true
                }
                R.id.nav_schedule -> {
                    binding.tvHeaderTitle.text = "Today's Schedule"
                    true
                }
                else -> false
            }
        }
    }
}