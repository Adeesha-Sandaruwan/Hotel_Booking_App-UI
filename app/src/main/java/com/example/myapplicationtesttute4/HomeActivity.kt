package com.example.myapplicationtesttute4
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home)

        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottomNavigationView)
        bottomNavigation.selectedItemId = R.id.nav_home

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    return@setOnItemSelectedListener true
                }
                R.id.nav_bookings -> {
                    startActivity(Intent(this, BookingActivity::class.java))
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

        val hotel_select: ImageView = findViewById<ImageView>(R.id.book_hotel)
        hotel_select.setOnClickListener {
            val intent = Intent(this, BookedHotelActivity::class.java)
            startActivity(intent)
        }
    }
}