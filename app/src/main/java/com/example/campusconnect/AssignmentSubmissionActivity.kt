package com.example.campusconnect

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class AssignmentSubmissionActivity : AppCompatActivity() {

    private var isFileSelected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_assignment_submission)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvAssignmentTitle = findViewById<TextView>(R.id.tvAssignmentTitle)
        val btnUploadFile = findViewById<LinearLayout>(R.id.btnUploadFile)
        val tvFileName = findViewById<TextView>(R.id.tvFileName)
        val btnFinalSubmit = findViewById<MaterialButton>(R.id.btnFinalSubmit)

        val title = intent.getStringExtra("ASSIGNMENT_TITLE")
        if (!title.isNullOrEmpty()) {
            tvAssignmentTitle.text = title
        }

        btnBack.setOnClickListener {
            finish()
        }

        btnUploadFile.setOnClickListener {
            isFileSelected = true
            tvFileName.text = "Selected: Assignment_Submission_v1.pdf (1.8 MB)"
            Toast.makeText(this, "File attached successfully", Toast.LENGTH_SHORT).show()
        }

        btnFinalSubmit.setOnClickListener {
            if (!isFileSelected) {
                Toast.makeText(this, "Please attach a document file first!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Assignment submitted successfully!", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }
}
