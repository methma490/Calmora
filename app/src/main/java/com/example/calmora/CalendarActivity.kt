package com.example.calmora

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class CalendarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendar)

        // Back button → go back
        val btnBack:ImageView = findViewById(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        // Example: Save button just shows a toast (optional)
        val btnSave: Button = findViewById(R.id.saveTaskBtn)
        btnSave.setOnClickListener {
            startActivity(Intent(this, SubjectsActivity::class.java))
            finish()
        }

    }
}
