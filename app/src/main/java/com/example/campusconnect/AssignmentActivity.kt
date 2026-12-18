package com.example.campusconnect

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class AssignmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_assignment)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnSubmit1 = findViewById<MaterialButton>(R.id.btnSubmit1)
        val btnSubmit2 = findViewById<MaterialButton>(R.id.btnSubmit2)

        btnBack.setOnClickListener {
            finish()
        }

        val openSubmission = { title: String ->
            val intent = Intent(this, AssignmentSubmissionActivity::class.java)
            intent.putExtra("ASSIGNMENT_TITLE", title)
            startActivity(intent)
        }

        btnSubmit1.setOnClickListener { openSubmission("Binary Search Tree Implementation") }
        btnSubmit2.setOnClickListener { openSubmission("Process Scheduling Simulator") }
    }
}
