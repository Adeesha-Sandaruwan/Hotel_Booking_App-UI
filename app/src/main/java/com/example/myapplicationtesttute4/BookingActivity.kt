package com.example.myapplicationtesttute4

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class BookingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.booking)

        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottomNavigationView)
        bottomNavigation.selectedItemId = R.id.nav_bookings

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    return@setOnItemSelectedListener true
                }
                R.id.nav_bookings -> {
                    return@setOnItemSelectedListener true
                }
                R.id.nav_saved -> {
                    startActivity(Intent(this, WishlistActivity::class.java))
                    return@setOnItemSelectedListener true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    return@setOnItemSelectedListener true
                }
            }
            false
        }

        val beach_reciept: ImageView = findViewById<ImageView>(R.id.beach_reciept)
        beach_reciept.setOnClickListener {
            val intent = Intent(this, RecieptActivity::class.java)
            startActivity(intent)
        }
    }
}


