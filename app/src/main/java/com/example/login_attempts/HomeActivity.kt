package com.example.login_attempts

import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

class HomeActivity : AppCompatActivity() {

    private lateinit var sp: SharedPreferences
    private lateinit var btnLogout: Button
    private lateinit var btnVisitWebsite: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        sp = getSharedPreferences("LoginData", MODE_PRIVATE)
        btnLogout = findViewById(R.id.btnLogout)
        btnVisitWebsite = findViewById(R.id.btnVisitWebsite)

        btnVisitWebsite.setOnClickListener {
            val appUrl = getString(R.string.app_url)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(appUrl))
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            sp.edit {
                putBoolean("isLoggedIn", false)
            }
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
