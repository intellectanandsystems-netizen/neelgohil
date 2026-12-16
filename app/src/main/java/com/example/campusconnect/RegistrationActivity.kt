package com.example.campusconnect

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import java.util.Calendar

class RegistrationActivity : AppCompatActivity() {

    private lateinit var etFullName: TextInputEditText
    private lateinit var etRegEmail: TextInputEditText
    private lateinit var etMobile: TextInputEditText
    private lateinit var etRegPassword: TextInputEditText
    private lateinit var etConfirmPassword: TextInputEditText
    private lateinit var spinnerCourse: Spinner
    private lateinit var spinnerSemester: Spinner
    private lateinit var rgGender: RadioGroup
    private lateinit var etDob: TextInputEditText
    private lateinit var btnRegister: MaterialButton
    private lateinit var tvLoginLink: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        etFullName = findViewById(R.id.etFullName)
        etRegEmail = findViewById(R.id.etRegEmail)
        etMobile = findViewById(R.id.etMobile)
        etRegPassword = findViewById(R.id.etRegPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        spinnerCourse = findViewById(R.id.spinnerCourse)
        spinnerSemester = findViewById(R.id.spinnerSemester)
        rgGender = findViewById(R.id.rgGender)
        etDob = findViewById(R.id.etDob)
        btnRegister = findViewById(R.id.btnRegister)
        tvLoginLink = findViewById(R.id.tvLoginLink)

        setupSpinners()
        setupDatePicker()

        btnRegister.setOnClickListener {
            performRegistration()
        }

        tvLoginLink.setOnClickListener {
            finish()
        }
    }

    private fun setupSpinners() {
        val courses = arrayOf("B.Tech Computer Science", "B.Tech Electronics", "B.Sc Data Science", "MBA", "MCA", "M.Tech")
        val courseAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, courses)
        courseAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCourse.adapter = courseAdapter

        val semesters = arrayOf("Semester 1", "Semester 2", "Semester 3", "Semester 4", "Semester 5", "Semester 6", "Semester 7", "Semester 8")
        val semAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, semesters)
        semAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSemester.adapter = semAdapter
    }

    private fun setupDatePicker() {
        etDob.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar[Calendar.YEAR] - 18
            val month = calendar[Calendar.MONTH]
            val day = calendar[Calendar.DAY_OF_MONTH]

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formattedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    etDob.setText(formattedDate)
                },
                year,
                month,
                day,
            )
            datePickerDialog.show()
        }
    }

    private fun performRegistration() {
        val name = etFullName.text.toString().trim()
        val email = etRegEmail.text.toString().trim()
        val mobile = etMobile.text.toString().trim()
        val password = etRegPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()
        val dob = etDob.text.toString().trim()

        if (name.isEmpty()) {
            etFullName.error = "Please enter your full name"
            etFullName.requestFocus()
            return
        }

        if (email.isEmpty()) {
            etRegEmail.error = "Please enter your email"
            etRegEmail.requestFocus()
            return
        }

        if (mobile.isEmpty()) {
            etMobile.error = "Please enter your mobile number"
            etMobile.requestFocus()
            return
        }

        if (password.isEmpty()) {
            etRegPassword.error = "Please enter your password"
            etRegPassword.requestFocus()
            return
        }

        if (password.length < 6) {
            etRegPassword.error = "Password must be at least 6 characters"
            etRegPassword.requestFocus()
            return
        }

        if (confirmPassword.isEmpty()) {
            etConfirmPassword.error = "Please confirm your password"
            etConfirmPassword.requestFocus()
            return
        }

        if (password != confirmPassword) {
            etConfirmPassword.error = "Passwords do not match!"
            etConfirmPassword.requestFocus()
            return
        }

        if (dob.isEmpty()) {
            etDob.error = "Please select your Date of Birth"
            return
        }

        Toast.makeText(this, "Registration Successful! Please login.", Toast.LENGTH_LONG).show()
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
