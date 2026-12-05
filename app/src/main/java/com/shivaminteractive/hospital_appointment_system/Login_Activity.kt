package com.shivaminteractive.hospital_appointment_system

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.shivaminteractive.hospital_appointment_system.databinding.ActivityLoginBinding
import com.shivaminteractive.hospital_appointment_system.ui.login.LoginEvent
import com.shivaminteractive.hospital_appointment_system.ui.login.LoginViewModel

class Login_Activity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupListeners()
    }

    private fun setupListeners() {
        binding.btLogin.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val password = binding.passInput.text.toString()
            viewModel.onLoginClicked(email, password)
        }

        binding.btnRegistation.setOnClickListener {
            viewModel.onRegisterClicked()
        }
    }

    private fun setupObservers() {
        viewModel.loginEvent.observe(this) { event ->
            event ?: return@observe
            when (event) {
                is LoginEvent.NavigateToDoctorDashboard -> {
                    startActivity(Intent(this, Doctor_DashBoard_Activity::class.java))
                    finish()
                }
                is LoginEvent.NavigateToPatientDashboard -> {
                    startActivity(Intent(this, patient_dashboard_activity::class.java))
                    finish()
                }
                is LoginEvent.NavigateToRegistration -> {
                    startActivity(Intent(this, Registration_Actvity::class.java))
                }
                is LoginEvent.ShowError -> {
                    binding.passInput.text?.clear()
                    Toast.makeText(this, event.message, Toast.LENGTH_LONG).show()
                }
            }
            viewModel.onEventHandled()
        }
    }
}
