package com.shivaminteractive.hospital_appointment_system

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.shivaminteractive.hospital_appointment_system.databinding.FragmentDoctorRagistrationFragementBinding
import com.shivaminteractive.hospital_appointment_system.ui.registration.RegistrationViewModel
import java.util.Calendar

class DoctorRagistrationFragement : Fragment() {

    private var _binding: FragmentDoctorRagistrationFragementBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: RegistrationViewModel
    private var gender: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDoctorRagistrationFragementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(requireActivity())[RegistrationViewModel::class.java]

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        binding.DoctorDateOfBirth.setOnClickListener {
            showDatePicker()
        }

        binding.genderGroup.setOnCheckedChangeListener { group, checkedId ->
            val selectedRadioButton = group.findViewById<RadioButton>(checkedId)
            gender = selectedRadioButton?.text?.toString() ?: ""
        }

        binding.btnRegistation.setOnClickListener {
            val fullname = binding.DoctorFullName.text.toString()
            val email = binding.emailInput.text.toString()
            val phone = binding.DoctorPhone.text.toString()
            val dob = binding.DoctorDateOfBirth.text.toString()
            val licence = binding.DoctorLicenceNo.text.toString()
            val specialization = binding.sep.selectedItem?.toString() ?: ""
            val password = binding.doctorPassword.text.toString()
            val confirmPassword = binding.doctorConfirmPassword.text.toString()
            val isConsent = binding.consent.isChecked

            viewModel.registerDoctor(
                fullname = fullname,
                email = email,
                phoneNumber = phone,
                dob = dob,
                licence = licence,
                specialization = specialization,
                gender = gender,
                password = password,
                confirmPassword = confirmPassword,
                isConsentChecked = isConsent
            )
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val datePicker = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->
                val selectedDate = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear)
                binding.DoctorDateOfBirth.setText(selectedDate)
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
