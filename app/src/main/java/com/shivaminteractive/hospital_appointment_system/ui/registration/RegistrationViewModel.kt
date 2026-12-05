package com.shivaminteractive.hospital_appointment_system.ui.registration

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.shivaminteractive.hospital_appointment_system.data.model.AuthResult
import com.shivaminteractive.hospital_appointment_system.data.model.User
import com.shivaminteractive.hospital_appointment_system.data.repository.AuthRepository
import com.shivaminteractive.hospital_appointment_system.data.repository.AuthRepositoryImpl

enum class RegistrationTab {
    DOCTOR,
    PATIENT
}

sealed class RegistrationEvent {
    data class NavigateToPatientDashboard(val user: User.PatientUser) : RegistrationEvent()
    data class NavigateToDoctorDashboard(val user: User.DoctorUser) : RegistrationEvent()
    data class ShowError(val message: String) : RegistrationEvent()
}

class RegistrationViewModel(
    private val repository: AuthRepository = AuthRepositoryImpl()
) : ViewModel() {

    private val _currentTab = MutableLiveData(RegistrationTab.DOCTOR)
    val currentTab: LiveData<RegistrationTab> = _currentTab

    private val _registrationEvent = MutableLiveData<RegistrationEvent?>()
    val registrationEvent: LiveData<RegistrationEvent?> = _registrationEvent

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun selectTab(tab: RegistrationTab) {
        _currentTab.value = tab
    }

    fun registerPatient(
        fullname: String,
        gender: String,
        email: String,
        phoneNumber: String,
        bloodGroup: String,
        password: String,
        confirmPassword: String,
        isConsentChecked: Boolean,
        dob: String = "",
        address: String = ""
    ) {
        if (!isConsentChecked) {
            _registrationEvent.value = RegistrationEvent.ShowError("Please tick the terms and conditions checkbox")
            return
        }
        if (fullname.isBlank() || email.isBlank() || password.isBlank()) {
            _registrationEvent.value = RegistrationEvent.ShowError("Please fill in all required fields")
            return
        }
        if (password != confirmPassword) {
            _registrationEvent.value = RegistrationEvent.ShowError("Passwords do not match!")
            return
        }

        _isLoading.value = true
        repository.registerPatient(fullname, gender, email, phoneNumber, bloodGroup, password, dob, address) { result ->
            _isLoading.value = false
            when (result) {
                is AuthResult.Success -> {
                    if (result.user is User.PatientUser) {
                        _registrationEvent.value = RegistrationEvent.NavigateToPatientDashboard(result.user)
                    }
                }
                is AuthResult.Error -> {
                    _registrationEvent.value = RegistrationEvent.ShowError(result.message)
                }
            }
        }
    }

    fun registerDoctor(
        fullname: String,
        email: String,
        phoneNumber: String,
        dob: String,
        licence: String,
        specialization: String,
        gender: String,
        password: String,
        confirmPassword: String,
        isConsentChecked: Boolean
    ) {
        if (!isConsentChecked) {
            _registrationEvent.value = RegistrationEvent.ShowError("Please tick the terms and conditions checkbox")
            return
        }
        if (fullname.isBlank() || email.isBlank() || password.isBlank()) {
            _registrationEvent.value = RegistrationEvent.ShowError("Please fill in all required fields")
            return
        }
        if (password != confirmPassword) {
            _registrationEvent.value = RegistrationEvent.ShowError("Passwords do not match!")
            return
        }

        _isLoading.value = true
        repository.registerDoctor(fullname, email, phoneNumber, dob, licence, specialization, gender, password) { result ->
            _isLoading.value = false
            when (result) {
                is AuthResult.Success -> {
                    if (result.user is User.DoctorUser) {
                        _registrationEvent.value = RegistrationEvent.NavigateToDoctorDashboard(result.user)
                    }
                }
                is AuthResult.Error -> {
                    _registrationEvent.value = RegistrationEvent.ShowError(result.message)
                }
            }
        }
    }

    fun onEventHandled() {
        _registrationEvent.value = null
    }
}
