package com.shivaminteractive.hospital_appointment_system

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.shivaminteractive.hospital_appointment_system.databinding.ActivityPatientProfileBinding
import com.shivaminteractive.hospital_appointment_system.ui.profile.ProfileViewModel

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPatientProfileBinding
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityPatientProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val fullname = intent.getStringExtra("fullname")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")
        val phone = intent.getStringExtra("phone_no")
        val bloodgroup = intent.getStringExtra("BloodGroup")

        viewModel.loadProfile(fullname, gender, email, phone, bloodgroup)

        viewModel.profileState.observe(this) { user ->
            binding.Name.text = user.fullname
            binding.tvEmail.text = user.email
            binding.tvGender.text = user.gender
            binding.tvPhone.text = user.phoneNumber
            binding.tvBloodGroup.text = user.bloodGroup
        }
    }
}
