package com.shivaminteractive.hospital_appointment_system

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.shivaminteractive.hospital_appointment_system.databinding.FragmentPatientRegistrationBinding
import com.shivaminteractive.hospital_appointment_system.ui.registration.RegistrationViewModel
import java.util.Calendar

class Patient_registration_Fragment : Fragment() {

    private var _binding: FragmentPatientRegistrationBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: RegistrationViewModel
    private var gender: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPatientRegistrationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(requireActivity())[RegistrationViewModel::class.java]

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        binding.patientDateOfBirth.setOnClickListener {
            showDatePicker()
        }

        binding.patientGenderGroup.setOnCheckedChangeListener { group, checkedId ->
            val selectedRadioButton = group.findViewById<RadioButton>(checkedId)
            gender = selectedRadioButton?.text?.toString() ?: ""
        }

        binding.btnpatientregistation.setOnClickListener {
            val bloodGroup = binding.BloodGroup.selectedItem?.toString() ?: ""
            val fullname = binding.patientFullName.text.toString()
            val email = binding.emailInput.text.toString()
            val phone = binding.patientPhone.text.toString()
            val password = binding.patientPassword.text.toString()
            val confirmPassword = binding.patientConfirmPassword.text.toString()
            val isConsent = binding.concent.isChecked
            val dob = binding.patientDateOfBirth.text.toString()
            val address = binding.patientAddress.text.toString()

            viewModel.registerPatient(
                fullname = fullname,
                gender = gender,
                email = email,
                phoneNumber = phone,
                bloodGroup = bloodGroup,
                password = password,
                confirmPassword = confirmPassword,
                isConsentChecked = isConsent,
                dob = dob,
                address = address
            )
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val datePicker = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->
                val selectedDate = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear)
                binding.patientDateOfBirth.setText(selectedDate)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePicker.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
