package com.shivaminteractive.hospital_appointment_system

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.shivaminteractive.hospital_appointment_system.databinding.ActivityRegistrationActvityBinding
import com.shivaminteractive.hospital_appointment_system.ui.registration.RegistrationEvent
import com.shivaminteractive.hospital_appointment_system.ui.registration.RegistrationTab
import com.shivaminteractive.hospital_appointment_system.ui.registration.RegistrationViewModel

class Registration_Actvity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationActvityBinding
    val viewModel: RegistrationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRegistrationActvityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            viewModel.selectTab(RegistrationTab.DOCTOR)
        }

        setupObservers()
        setupListeners()
    }

    private fun setupListeners() {
        binding.DoctorRegistration.setOnClickListener {
            viewModel.selectTab(RegistrationTab.DOCTOR)
        }

        binding.PatientRegistration.setOnClickListener {
            viewModel.selectTab(RegistrationTab.PATIENT)
        }
    }

    private fun setupObservers() {
        viewModel.currentTab.observe(this) { tab ->
            when (tab) {
                RegistrationTab.DOCTOR -> setDoctorView()
                RegistrationTab.PATIENT -> setPatientView()
                else -> {}
            }
        }

        viewModel.registrationEvent.observe(this) { event ->
            event ?: return@observe
            when (event) {
                is RegistrationEvent.NavigateToPatientDashboard -> {
                    val intent = Intent(this, patient_dashboard_activity::class.java).apply {
                        putExtra("fullname", event.user.fullname)
                        putExtra("gender", event.user.gender)
                        putExtra("email", event.user.email)
                        putExtra("phone_no", event.user.phoneNumber)
                        putExtra("BloodGroup", event.user.bloodGroup)
                    }
                    startActivity(intent)
                    finish()
                }
                is RegistrationEvent.ShowError -> {
                    Toast.makeText(this, event.message, Toast.LENGTH_LONG).show()
                }
            }
            viewModel.onEventHandled()
        }
    }

    private fun setPatientView() {
        binding.PatientRegistration.setTextColor(ContextCompat.getColor(this, R.color.white))
        binding.DoctorRegistration.setTextColor(ContextCompat.getColor(this, R.color.black))

        binding.DoctorRegistration.setBackgroundResource(R.drawable.noramlbtn)
        binding.PatientRegistration.setBackgroundResource(R.drawable.login)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, Patient_registration_Fragment())
            .commit()
    }

    private fun setDoctorView() {
        binding.DoctorRegistration.setBackgroundResource(R.drawable.login)
        binding.PatientRegistration.setBackgroundResource(R.drawable.noramlbtn)

        binding.PatientRegistration.setTextColor(ContextCompat.getColor(this, R.color.black))
        binding.DoctorRegistration.setTextColor(ContextCompat.getColor(this, R.color.white))

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, DoctorRagistrationFragement())
            .commit()
    }

    fun takedata(fullname: String, gender: String, email: String, phoneNumber: String, bloodgroup: String, status: String) {
        if (status == "Patient") {
            viewModel.registerPatient(
                fullname = fullname,
                gender = gender,
                email = email,
                phoneNumber = phoneNumber,
                bloodGroup = bloodgroup,
                password = "",
                confirmPassword = "",
                isConsentChecked = true
            )
        }
    }
}
