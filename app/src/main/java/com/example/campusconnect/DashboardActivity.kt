package com.example.campusconnect

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class DashboardActivity : AppCompatActivity() {

    private lateinit var tvWelcomeName: TextView
    private lateinit var cardProfile: MaterialCardView
    private lateinit var cardAttendance: MaterialCardView
    private lateinit var cardTimetable: MaterialCardView
    private lateinit var cardAssignments: MaterialCardView
    private lateinit var cardExams: MaterialCardView
    private lateinit var cardResults: MaterialCardView
    private lateinit var btnLogout: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        tvWelcomeName = findViewById(R.id.tvWelcomeName)
        cardProfile = findViewById(R.id.cardProfile)
        cardAttendance = findViewById(R.id.cardAttendance)
        cardTimetable = findViewById(R.id.cardTimetable)
        cardAssignments = findViewById(R.id.cardAssignments)
        cardExams = findViewById(R.id.cardExams)
        cardResults = findViewById(R.id.cardResults)
        btnLogout = findViewById(R.id.btnLogout)

        val userEmail = intent.getStringExtra("USER_EMAIL")
        val username = if (!userEmail.isNullOrEmpty()) {
            userEmail.substringBefore("@")
                .replace(".", " ")
                .replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
        } else {
            getString(R.string.default_student_name)
        }
        tvWelcomeName.text = getString(R.string.greeting_student, username)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        cardProfile.setOnClickListener {
            showFeatureToast("Profile")
        }

        cardAttendance.setOnClickListener {
            showFeatureToast("Attendance")
        }

        cardTimetable.setOnClickListener {
            showFeatureToast("Timetable")
        }

        cardAssignments.setOnClickListener {
            showFeatureToast("Assignments")
        }

        cardExams.setOnClickListener {
            showFeatureToast("Examinations")
        }

        cardResults.setOnClickListener {
            showFeatureToast("Results")
        }

        btnLogout.setOnClickListener {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun showFeatureToast(featureName: String) {
        Toast.makeText(this, "$featureName section selected", Toast.LENGTH_SHORT).show()
    }
}
