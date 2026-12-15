package com.example.login_attempts

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistrationActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etMobile: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var spCourse: Spinner
    private lateinit var cbTerms: CheckBox
    private lateinit var txtTermsLink: TextView
    private lateinit var btnRegister: Button
    private lateinit var btnClear: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etMobile = findViewById(R.id.etMobile)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        rgGender = findViewById(R.id.rgGender)
        spCourse = findViewById(R.id.spCourse)
        cbTerms = findViewById(R.id.cbTerms)
        txtTermsLink = findViewById(R.id.txtTermsLink)
        btnRegister = findViewById(R.id.btnRegister)
        btnClear = findViewById(R.id.btnClear)

        // Spinner data
        val courses = arrayOf(
            "Select Course",
            "BCA",
            "BSc IT",
            "MCA",
            "MSc IT",
            "Data Analytics",
            "Cyber Security"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            courses
        )

        spCourse.adapter = adapter

        // Open Terms URL
        txtTermsLink.setOnClickListener {
            val termsUrl = getString(R.string.terms_url)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(termsUrl))
            startActivity(intent)
        }

        // Register button
        btnRegister.setOnClickListener {

            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val mobile = etMobile.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            if (name.isEmpty()) {
                etName.error = "Enter your name"
            } else if (email.isEmpty() ||
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
            ) {
                etEmail.error = "Enter valid email"
            } else if (!mobile.matches(Regex("[0-9]{10}"))) {
                etMobile.error = "Enter valid 10 digit mobile number"
            } else if (password.length < 6) {
                etPassword.error = "Minimum 6 characters required"
            } else if (password != confirmPassword) {
                etConfirmPassword.error = "Passwords do not match"
            } else if (rgGender.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Select gender", Toast.LENGTH_SHORT).show()
            } else if (spCourse.selectedItemPosition == 0) {
                Toast.makeText(this, "Select course", Toast.LENGTH_SHORT).show()
            } else if (!cbTerms.isChecked) {
                Toast.makeText(this, "Accept terms and conditions", Toast.LENGTH_SHORT).show()
            } else {
                val selectedId = rgGender.checkedRadioButtonId
                val selectedGender =
                    findViewById<RadioButton>(selectedId).text.toString()

                val course = spCourse.selectedItem.toString()

                Toast.makeText(
                    this,
                    "Registration Successful!\n$name ($selectedGender)\n$course",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        // Clear button
        btnClear.setOnClickListener {
            etName.text.clear()
            etEmail.text.clear()
            etMobile.text.clear()
            etPassword.text.clear()
            etConfirmPassword.text.clear()

            rgGender.clearCheck()
            spCourse.setSelection(0)
            cbTerms.isChecked = false

            Toast.makeText(
                this,
                "Form Cleared",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
