package com.shivaminteractive.hospital_appointment_system.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.shivaminteractive.hospital_appointment_system.data.model.User

class ProfileViewModel : ViewModel() {

    private val _profileState = MutableLiveData<User.PatientUser>()
    val profileState: LiveData<User.PatientUser> = _profileState

    fun loadProfile(
        uid: String?,
        fullname: String?,
        gender: String?,
        email: String?,
        phoneNumber: String?,
        bloodGroup: String?
    ) {
        _profileState.value = User.PatientUser(
            uid = uid ?: "",
            fullname = fullname ?: "",
            email = email ?: "",
            phoneNumber = phoneNumber ?: "",
            gender = gender ?: "",
            bloodGroup = bloodGroup ?: ""
        )
    }
}
