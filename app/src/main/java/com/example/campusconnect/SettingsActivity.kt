package com.example.campusconnect

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.materialswitch.MaterialSwitch

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val rowEditProfile = findViewById<RelativeLayout>(R.id.rowEditProfile)
        val rowChangePassword = findViewById<RelativeLayout>(R.id.rowChangePassword)
        val switchNotifications = findViewById<MaterialSwitch>(R.id.switchNotifications)
        val switchDarkMode = findViewById<MaterialSwitch>(R.id.switchDarkMode)
        val rowAbout = findViewById<RelativeLayout>(R.id.rowAbout)
        val btnLogoutSettings = findViewById<MaterialButton>(R.id.btnLogoutSettings)

        btnBack.setOnClickListener {
            finish()
        }

        rowEditProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        rowChangePassword.setOnClickListener {
            Toast.makeText(this, "Password reset email sent.", Toast.LENGTH_SHORT).show()
        }

        switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            val status = if (isChecked) "enabled" else "disabled"
            Toast.makeText(this, "Notifications $status", Toast.LENGTH_SHORT).show()
        }

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            val mode = if (isChecked) "enabled" else "disabled"
            Toast.makeText(this, "Dark Mode $mode", Toast.LENGTH_SHORT).show()
        }

        rowAbout.setOnClickListener {
            Toast.makeText(this, "CampusConnect v1.0.0 • College Management System", Toast.LENGTH_LONG).show()
        }

        btnLogoutSettings.setOnClickListener {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
