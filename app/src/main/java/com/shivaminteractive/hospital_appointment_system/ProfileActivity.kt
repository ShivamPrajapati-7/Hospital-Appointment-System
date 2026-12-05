package com.shivaminteractive.hospital_appointment_system

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.shivaminteractive.hospital_appointment_system.databinding.FragmentPatientInfoPageBinding
import com.shivaminteractive.hospital_appointment_system.ui.profile.ProfileViewModel

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: FragmentPatientInfoPageBinding
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = FragmentPatientInfoPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val uid = intent.getStringExtra("uid") ?: FirebaseAuth.getInstance().currentUser?.uid
        val fullname = intent.getStringExtra("fullname")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")
        val phone = intent.getStringExtra("phone_no")
        val bloodgroup = intent.getStringExtra("BloodGroup")

        viewModel.loadProfile(uid, fullname, gender, email, phone, bloodgroup)

        viewModel.profileState.observe(this) { user ->
            binding.tvPatientName.text = "Name: ${user.fullname}"
            binding.tvPatientGender.text = "Gender: ${user.gender}"
            binding.tvPatientPhone.text = "Phone: ${user.phoneNumber}"
            binding.tvBloodGroup.text = "Blood Group: ${user.bloodGroup}"
        }
    }
}
