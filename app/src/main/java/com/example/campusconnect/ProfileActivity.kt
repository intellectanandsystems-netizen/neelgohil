package com.example.campusconnect

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnEditProfile = findViewById<MaterialButton>(R.id.btnEditProfile)

        btnBack.setOnClickListener {
            finish()
        }

        btnEditProfile.setOnClickListener {
            Toast.makeText(this, "Edit Profile feature selected", Toast.LENGTH_SHORT).show()
        }
    }
}
