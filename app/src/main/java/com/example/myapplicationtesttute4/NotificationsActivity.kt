package com.example.myapplicationtesttute4

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class NotificationsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.notifications)

        val backButton: ImageButton = findViewById(R.id.backButton1)
        backButton.setOnClickListener {
            finish()
        }
    }


}


