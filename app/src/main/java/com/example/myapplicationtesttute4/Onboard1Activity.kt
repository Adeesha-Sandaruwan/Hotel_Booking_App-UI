package com.example.myapplicationtesttute4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Onboard1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.onboard_1)

        val nextButton: Button = findViewById(R.id.on1)
        nextButton.setOnClickListener {
            val intent = Intent(this, Onboard2Activity::class.java)
            startActivity(intent)
        }
    }
}