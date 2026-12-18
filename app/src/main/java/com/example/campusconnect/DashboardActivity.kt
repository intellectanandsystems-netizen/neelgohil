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
    private lateinit var cardFees: MaterialCardView
    private lateinit var cardNotice: MaterialCardView
    private lateinit var cardFeedback: MaterialCardView
    private lateinit var cardSettings: MaterialCardView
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
        cardFees = findViewById(R.id.cardFees)
        cardNotice = findViewById(R.id.cardNotice)
        cardFeedback = findViewById(R.id.cardFeedback)
        cardSettings = findViewById(R.id.cardSettings)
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
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        cardAttendance.setOnClickListener {
            startActivity(Intent(this, AttendanceActivity::class.java))
        }

        cardTimetable.setOnClickListener {
            startActivity(Intent(this, TimetableActivity::class.java))
        }

        cardAssignments.setOnClickListener {
            startActivity(Intent(this, AssignmentActivity::class.java))
        }

        cardExams.setOnClickListener {
            startActivity(Intent(this, ExaminationActivity::class.java))
        }

        cardResults.setOnClickListener {
            startActivity(Intent(this, ResultActivity::class.java))
        }

        cardFees.setOnClickListener {
            startActivity(Intent(this, FeesActivity::class.java))
        }

        cardNotice.setOnClickListener {
            startActivity(Intent(this, NoticeActivity::class.java))
        }

        cardFeedback.setOnClickListener {
            startActivity(Intent(this, FeedbackActivity::class.java))
        }

        cardSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        btnLogout.setOnClickListener {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
