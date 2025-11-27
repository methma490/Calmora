package com.example.calmora

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import com.example.calmora.R

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        
        // Show splash screen for 2 seconds then go to On1Activity
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, On1Activity::class.java))
            finish()
        }, 2000)
    }
}
