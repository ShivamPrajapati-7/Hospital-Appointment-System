package com.shivaminteractive.hospital_appointment_system.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.shivaminteractive.hospital_appointment_system.data.model.AuthResult
import com.shivaminteractive.hospital_appointment_system.data.model.User
import com.shivaminteractive.hospital_appointment_system.data.repository.AuthRepository
import com.shivaminteractive.hospital_appointment_system.data.repository.AuthRepositoryImpl

sealed class LoginEvent {
    object NavigateToDoctorDashboard : LoginEvent()
    object NavigateToPatientDashboard : LoginEvent()
    object NavigateToRegistration : LoginEvent()
    data class ShowError(val message: String) : LoginEvent()
}

class LoginViewModel(
    private val repository: AuthRepository = AuthRepositoryImpl()
) : ViewModel() {

    private val _loginEvent = MutableLiveData<LoginEvent?>()
    val loginEvent: LiveData<LoginEvent?> = _loginEvent

    fun onLoginClicked(emailOrUsername: String, password: String) {
        when (val result = repository.login(emailOrUsername, password)) {
            is AuthResult.Success -> {
                when (result.user) {
                    is User.DoctorUser -> _loginEvent.value = LoginEvent.NavigateToDoctorDashboard
                    is User.PatientUser -> _loginEvent.value = LoginEvent.NavigateToPatientDashboard
                }
            }
            is AuthResult.Error -> {
                _loginEvent.value = LoginEvent.ShowError(result.message)
            }
        }
    }

    fun onRegisterClicked() {
        _loginEvent.value = LoginEvent.NavigateToRegistration
    }

    fun onEventHandled() {
        _loginEvent.value = null
    }
}
