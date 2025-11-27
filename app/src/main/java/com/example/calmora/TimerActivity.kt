package com.example.calmora

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class TimerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_timer)

        // Back arrow → go back
        val btnBack=findViewById<ImageView>(R.id.backArrow3)
        btnBack.setOnClickListener {
            finish()
        }


    }
}
