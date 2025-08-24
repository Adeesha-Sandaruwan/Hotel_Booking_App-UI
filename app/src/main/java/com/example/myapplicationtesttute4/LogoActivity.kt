package com.example.myapplicationtesttute4 //main package name

import android.content.Intent //we use to start activities
import android.os.Bundle //A key value storage like savedInstanceState
import android.os.Handler //helps to run a code after a delay
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity //base class for activiries with modern compatability features

class LogoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.logo)

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Onboard1Activity::class.java)
            startActivity(intent)
        },2000)
    }
}