package com.example.myapplicationtesttute4

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile)

        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottomNavigationView)
        bottomNavigation.selectedItemId = R.id.nav_profile

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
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
                    return@setOnItemSelectedListener true
                }
            }
            false
        }

        val wish: ImageView = findViewById<ImageView>(R.id.wish)
        wish.setOnClickListener {
            val intent = Intent(this, WishlistActivity::class.java)
            startActivity(intent)
        }

        val notifications: ImageView = findViewById<ImageView>(R.id.notifications)
        notifications.setOnClickListener {
            val intent = Intent(this, NotificationsActivity::class.java)
            startActivity(intent)
        }

        val rewards: ImageView = findViewById<ImageView>(R.id.rewards)
        rewards.setOnClickListener {
            val intent = Intent(this, RewardsActivity::class.java)
            startActivity(intent)
        }

        val booking: ImageView = findViewById<ImageView>(R.id.booking)
        booking.setOnClickListener {
            val intent = Intent(this, BookingActivity::class.java)
            startActivity(intent)
        }



        val logout_b: ImageView = findViewById<ImageView>(R.id.logout_b)
        logout_b.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }


        val logout: TextView = findViewById(R.id.logout)
        logout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

    }
}


