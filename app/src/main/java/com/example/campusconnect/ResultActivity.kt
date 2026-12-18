package com.example.campusconnect

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val spinnerSemesterResult = findViewById<Spinner>(R.id.spinnerSemesterResult)

        btnBack.setOnClickListener {
            finish()
        }

        val semesters = arrayOf("Semester 5 (Spring 2024)", "Semester 4 (Fall 2023)", "Semester 3 (Spring 2023)", "Semester 2 (Fall 2022)", "Semester 1 (Spring 2022)")
        val semAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, semesters)
        semAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSemesterResult.adapter = semAdapter
    }
}
