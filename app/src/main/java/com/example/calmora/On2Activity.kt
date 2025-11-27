package com.example.calmora

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class On2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_on2)

        val btnNext = findViewById<Button>(R.id.btnNext1)
        btnNext.setOnClickListener {
            startActivity(Intent(this, On3Activity::class.java))
            finish()
        }
    }
}
