package com.example.gridlayoutdesign

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val cardProfile = findViewById<MaterialCardView>(R.id.card_profile)
        val cardCourses = findViewById<MaterialCardView>(R.id.card_courses)
        val cardAttendance = findViewById<MaterialCardView>(R.id.card_attendance)
        val cardAssignments = findViewById<MaterialCardView>(R.id.card_assignments)
        val cardResults = findViewById<MaterialCardView>(R.id.card_results)
        val cardContactUs = findViewById<MaterialCardView>(R.id.card_contact_us)

        cardProfile.setOnClickListener {
            val intent = Intent(this, StudentProfileActivity::class.java)
            startActivity(intent)
        }

        cardCourses.setOnClickListener {
            val intent = Intent(this, CoursesActivity::class.java)
            startActivity(intent)
        }

        cardAttendance.setOnClickListener {
            val intent = Intent(this, AttendanceActivity::class.java)
            startActivity(intent)
        }

        cardAssignments.setOnClickListener {
            val intent = Intent(this, AssignmentsActivity::class.java)
            startActivity(intent)
        }

        cardResults.setOnClickListener {
            val intent = Intent(this, ResultsActivity::class.java)
            startActivity(intent)
        }

        cardContactUs.setOnClickListener {
            val intent = Intent(this, ContactUsActivity::class.java)
            startActivity(intent)
        }
    }
}