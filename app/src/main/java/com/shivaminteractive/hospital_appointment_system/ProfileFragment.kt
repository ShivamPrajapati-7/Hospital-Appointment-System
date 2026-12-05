package com.shivaminteractive.hospital_appointment_system

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.shivaminteractive.hospital_appointment_system.databinding.FragmentPatientInfoPageBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentPatientInfoPageBinding? = null
    private val binding get() = _binding!!

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPatientInfoPageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val uid = arguments?.getString("uid") ?: auth.currentUser?.uid
        if (!uid.isNullOrEmpty()) {
            loadUserData(uid)
        }
    }

    private fun loadUserData(uid: String) {
        db.collection("users").document(uid).get()
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    val name = doc.getString("fullname") ?: doc.getString("name") ?: "N/A"
                    val phone = doc.getString("phoneNumber") ?: doc.getString("phone") ?: "N/A"
                    val bloodGroup = doc.getString("bloodgroup") ?: doc.getString("BloodGroup") ?: "N/A"
                    val gender = doc.getString("gender") ?: "N/A"
                    val address = doc.getString("Address") ?: doc.getString("address") ?: "N/A"

                    binding.tvPatientName.text = "Name: $name"
                    binding.tvPatientGender.text = "Gender: $gender"
                    binding.tvPatientPhone.text = "Phone: $phone"
                    binding.tvBloodGroup.text = "Blood Group: $bloodGroup"
                    binding.tvAddress.text = "Address: $address"
                }
            }
            .addOnFailureListener { e ->
                context?.let {
                    Toast.makeText(it, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
