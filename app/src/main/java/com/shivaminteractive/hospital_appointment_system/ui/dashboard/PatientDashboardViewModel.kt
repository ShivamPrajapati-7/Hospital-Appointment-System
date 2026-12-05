package com.shivaminteractive.hospital_appointment_system.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.shivaminteractive.hospital_appointment_system.data.model.User

class PatientDashboardViewModel : ViewModel() {

    private val _patientUser = MutableLiveData<User.PatientUser>()
    val patientUser: LiveData<User.PatientUser> = _patientUser

    private val _greetingText = MutableLiveData<String>()
    val greetingText: LiveData<String> = _greetingText

    fun setPatientData(
        uid: String?,
        fullname: String?,
        gender: String?,
        email: String?,
        phoneNumber: String?,
        bloodGroup: String?
    ) {
        val user = User.PatientUser(
            uid = uid ?: "",
            fullname = fullname ?: "Patient",
            email = email ?: "",
            phoneNumber = phoneNumber ?: "",
            gender = gender ?: "",
            bloodGroup = bloodGroup ?: ""
        )
        _patientUser.value = user
        _greetingText.value = "Hello, ${user.fullname}"
    }
}
