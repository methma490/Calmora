package com.example.calmora

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SubjectsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subjects)


        // Start button → open TimerActivity
        val btnStartTimer=findViewById<Button>(R.id.start)
        btnStartTimer.setOnClickListener {
            startActivity(Intent(this, TimerActivity::class.java))
        }
        // Back arrow
        val backArrow=findViewById<ImageView>(R.id.backArrow1)
        backArrow.setOnClickListener {
            finish() // go back to previous page
        }
    }
}
