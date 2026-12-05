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
    data class ShowError(val message: String) : RegistrationEvent()
}

class RegistrationViewModel(
    private val repository: AuthRepository = AuthRepositoryImpl()
) : ViewModel() {

    private val _currentTab = MutableLiveData(RegistrationTab.DOCTOR)
    val currentTab: LiveData<RegistrationTab> = _currentTab

    private val _registrationEvent = MutableLiveData<RegistrationEvent?>()
    val registrationEvent: LiveData<RegistrationEvent?> = _registrationEvent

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
        isConsentChecked: Boolean
    ) {
        if (password != confirmPassword) {
            _registrationEvent.value = RegistrationEvent.ShowError("Passwords do not match!")
            return
        }

        when (val result = repository.registerPatient(fullname, gender, email, phoneNumber, bloodGroup)) {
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

    fun onEventHandled() {
        _registrationEvent.value = null
    }
}
