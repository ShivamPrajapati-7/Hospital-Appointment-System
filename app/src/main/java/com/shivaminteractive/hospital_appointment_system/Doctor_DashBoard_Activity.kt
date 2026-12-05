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
import com.shivaminteractive.hospital_appointment_system.databinding.ActivityDoctorDashBoardBinding
import com.shivaminteractive.hospital_appointment_system.ui.dashboard.DoctorDashboardViewModel

class Doctor_DashBoard_Activity : AppCompatActivity() {

    private lateinit var binding: ActivityDoctorDashBoardBinding
    private val viewModel: DoctorDashboardViewModel by viewModels()
    private var uid: String? = null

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

        uid = intent.getStringExtra("uid") ?: FirebaseAuth.getInstance().currentUser?.uid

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
                    true
                }
                R.id.nav_chat -> {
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
        return doctor_dashboard_Fragment().apply {
            arguments = Bundle().apply {
                putString("uid", uid)
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.doctor_fragment_container, fragment)
            .commit()
    }
}
