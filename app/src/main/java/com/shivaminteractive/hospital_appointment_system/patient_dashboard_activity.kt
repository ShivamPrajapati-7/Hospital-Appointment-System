package com.shivaminteractive.hospital_appointment_system

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth
import com.shivaminteractive.hospital_appointment_system.databinding.ActivityPatientDashboardBinding
import com.shivaminteractive.hospital_appointment_system.ui.dashboard.PatientDashboardViewModel

class patient_dashboard_activity : AppCompatActivity() {

    private lateinit var binding: ActivityPatientDashboardBinding
    private val viewModel: PatientDashboardViewModel by viewModels()
    private var uid: String? = null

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

        uid = intent.getStringExtra("uid") ?: FirebaseAuth.getInstance().currentUser?.uid

        val name = intent.getStringExtra("fullname")
        val gender = intent.getStringExtra("gender")
        val email = intent.getStringExtra("email")
        val phoneNumber = intent.getStringExtra("phone_no")
        val bloodgroup = intent.getStringExtra("BloodGroup")

        viewModel.setPatientData(uid, name, gender, email, phoneNumber, bloodgroup)

        if (savedInstanceState == null) {
            loadFragment(createDashboardFragment())
        }

        val navigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        navigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(createDashboardFragment())
                    true
                }
                R.id.nav_schadule -> {
                    loadFragment(all_Appointment_Fragment())
                    true
                }
                R.id.nav_chat -> {
                    loadFragment(chatFragment())
                    true
                }
                R.id.nav_profile -> {
                    val profileFragment = ProfileFragment().apply {
                        arguments = Bundle().apply {
                            putString("uid", uid)
                        }
                    }
                    loadFragment(profileFragment)
                    true
                }
                else -> false
            }
        }
    }

    private fun createDashboardFragment(): Fragment {
        return patient_dashboard_Fragment().apply {
            arguments = Bundle().apply {
                putString("uid", uid)
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.patient_fragment_container, fragment)
            .commit()
    }
}
