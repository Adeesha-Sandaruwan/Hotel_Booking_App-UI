package com.example.myapplicationtesttute4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BookedHotelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.booked_hotel)


        val gobackHome: TextView = findViewById(R.id.goback_home)
        gobackHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        val bookHotelButton: Button = findViewById(R.id.bookHotelButton)
        bookHotelButton.setOnClickListener {
            val intent = Intent(this, RecieptActivity::class.java)
            startActivity(intent)
        }



    }
}


