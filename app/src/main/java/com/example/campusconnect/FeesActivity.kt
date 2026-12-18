package com.example.campusconnect

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class FeesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fees)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnPayNow = findViewById<MaterialButton>(R.id.btnPayNow)

        btnBack.setOnClickListener {
            finish()
        }

        btnPayNow.setOnClickListener {
            Toast.makeText(this, "Redirecting to secure payment gateway...", Toast.LENGTH_SHORT).show()
        }
    }
}
