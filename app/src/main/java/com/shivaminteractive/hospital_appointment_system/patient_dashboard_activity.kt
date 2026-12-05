package com.shivaminteractive.hospital_appointment_system

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.shivaminteractive.hospital_appointment_system.databinding.ActivityPatientDashboardBinding
import com.shivaminteractive.hospital_appointment_system.ui.dashboard.PatientDashboardViewModel

class patient_dashboard_activity : AppCompatActivity() {

    private lateinit var binding: ActivityPatientDashboardBinding
    private val viewModel: PatientDashboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityPatientDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val name = intent.getStringExtra("fullname")
        val gender = intent.getStringExtra("gender")
        val email = intent.getStringExtra("email")
        val phoneNumber = intent.getStringExtra("phone_no")
        val bloodgroup = intent.getStringExtra("BloodGroup")

        viewModel.setPatientData(name, gender, email, phoneNumber, bloodgroup)

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_schadule -> true
                R.id.nav_chat -> true
                R.id.nav_profile -> {
                    val user = viewModel.patientUser.value
                    val intent = Intent(this, ProfileActivity::class.java).apply {
                        putExtra("fullname", user?.fullname ?: name)
                        putExtra("gender", user?.gender ?: gender)
                        putExtra("email", user?.email ?: email)
                        putExtra("phone_no", user?.phoneNumber ?: phoneNumber)
                        putExtra("BloodGroup", user?.bloodGroup ?: bloodgroup)
                    }
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }
    }
}
