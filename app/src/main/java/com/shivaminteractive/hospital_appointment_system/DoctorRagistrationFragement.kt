package com.shivaminteractive.hospital_appointment_system

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.shivaminteractive.hospital_appointment_system.databinding.FragmentDoctorRagistrationFragementBinding

class DoctorRagistrationFragement : Fragment() {

    private var _binding: FragmentDoctorRagistrationFragementBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDoctorRagistrationFragementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
