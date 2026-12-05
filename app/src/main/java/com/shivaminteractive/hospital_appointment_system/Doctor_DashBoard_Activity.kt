package com.shivaminteractive.hospital_appointment_system

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.shivaminteractive.hospital_appointment_system.databinding.ActivityDoctorDashBoardBinding
import com.shivaminteractive.hospital_appointment_system.ui.dashboard.DoctorDashboardViewModel

class Doctor_DashBoard_Activity : AppCompatActivity() {

    private lateinit var binding: ActivityDoctorDashBoardBinding
    private val viewModel: DoctorDashboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDoctorDashBoardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
