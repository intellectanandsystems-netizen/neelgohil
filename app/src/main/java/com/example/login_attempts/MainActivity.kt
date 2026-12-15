package com.example.login_attempts

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {

    private lateinit var ed1: EditText
    private lateinit var ed2: EditText
    private lateinit var btn1: Button
    private lateinit var txtAttempts: TextView
    private lateinit var btnGoToRegister: TextView
    private var cnt = 0

    private lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize SharedPreferences
        sp = getSharedPreferences("LoginData", MODE_PRIVATE)

        // Retrieve stored login status
        val status = sp.getBoolean("isLoggedIn", false)

        // If already logged in, navigate to HomeActivity
        if (status) {
            val i = Intent(this@MainActivity, HomeActivity::class.java)
            startActivity(i)
            finish()
            return
        }

        ed1 = findViewById(R.id.ed1)
        ed2 = findViewById(R.id.ed2)
        btn1 = findViewById(R.id.btn1)
        txtAttempts = findViewById(R.id.txtAttempts)
        btnGoToRegister = findViewById(R.id.btnGoToRegister)

        updateAttemptsText()

        btn1.setOnClickListener {
            val user = ed1.text.toString().trim()
            val pass = ed2.text.toString().trim()

            if (user == "admin" && pass == "admin") {

                // Store login status
                sp.edit {
                    putBoolean("isLoggedIn", true)
                }

                Toast.makeText(
                    applicationContext,
                    getString(R.string.welcome_home),
                    Toast.LENGTH_LONG
                ).show()

                // Navigate to HomeActivity
                val i = Intent(this@MainActivity, HomeActivity::class.java)
                startActivity(i)
                finish()

            } else {

                cnt++

                if (cnt >= 3) {
                    txtAttempts.text = getString(R.string.all_attempts_completed)
                    txtAttempts.setTextColor(ContextCompat.getColor(this, R.color.error_red))

                    Toast.makeText(
                        applicationContext,
                        getString(R.string.all_attempts_completed),
                        Toast.LENGTH_LONG
                    ).show()

                    btn1.isEnabled = false

                } else {
                    val remaining = 3 - cnt
                    updateAttemptsText()
                    txtAttempts.setTextColor(ContextCompat.getColor(this, R.color.error_red))

                    Toast.makeText(
                        applicationContext,
                        "Invalid Username or Password. Attempts left: $remaining",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        btnGoToRegister.setOnClickListener {
            val intent = Intent(this@MainActivity, RegistrationActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateAttemptsText() {
        val remaining = 3 - cnt
        txtAttempts.text = getString(R.string.attempts_left, remaining)
    }
}
