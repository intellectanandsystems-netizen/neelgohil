package com.example.campusconnect

import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class FeedbackActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feedback)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val spinnerSubject = findViewById<Spinner>(R.id.spinnerSubject)
        val tvFacultyName = findViewById<TextView>(R.id.tvFacultyName)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val etFeedbackText = findViewById<TextInputEditText>(R.id.etFeedbackText)
        val btnSubmitFeedback = findViewById<MaterialButton>(R.id.btnSubmitFeedback)

        btnBack.setOnClickListener {
            finish()
        }

        val subjects = arrayOf("Data Structures", "Operating Systems", "DBMS", "Computer Networks")
        val faculties = arrayOf("Dr. Robert Smith", "Prof. Sarah Jenkins", "Prof. Michael Chang", "Dr. Alan Turing")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, subjects)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSubject.adapter = adapter

        spinnerSubject.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                tvFacultyName.text = faculties[position]
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnSubmitFeedback.setOnClickListener {
            val rating = ratingBar.rating
            val text = etFeedbackText.text.toString().trim()

            if (text.isEmpty()) {
                etFeedbackText.error = "Please enter your feedback comments"
                return@setOnClickListener
            }

            Toast.makeText(this, "Thank you! Feedback submitted (Rating: $rating stars).", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}
