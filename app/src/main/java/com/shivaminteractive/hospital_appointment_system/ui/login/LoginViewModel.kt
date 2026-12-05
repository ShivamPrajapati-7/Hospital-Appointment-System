package com.shivaminteractive.hospital_appointment_system.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.shivaminteractive.hospital_appointment_system.data.model.AuthResult
import com.shivaminteractive.hospital_appointment_system.data.model.User
import com.shivaminteractive.hospital_appointment_system.data.repository.AuthRepository
import com.shivaminteractive.hospital_appointment_system.data.repository.AuthRepositoryImpl

sealed class LoginEvent {
    data class NavigateToDoctorDashboard(val user: User.DoctorUser) : LoginEvent()
    data class NavigateToPatientDashboard(val user: User.PatientUser) : LoginEvent()
    object NavigateToRegistration : LoginEvent()
    data class ShowError(val message: String) : LoginEvent()
}

class LoginViewModel(
    private val repository: AuthRepository = AuthRepositoryImpl()
) : ViewModel() {

    private val _loginEvent = MutableLiveData<LoginEvent?>()
    val loginEvent: LiveData<LoginEvent?> = _loginEvent

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun onLoginClicked(emailOrUsername: String, password: String) {
        if (emailOrUsername.isBlank() || password.isBlank()) {
            _loginEvent.value = LoginEvent.ShowError("Please enter email and password")
            return
        }

        _isLoading.value = true
        repository.login(emailOrUsername, password) { result ->
            _isLoading.value = false
            when (result) {
                is AuthResult.Success -> {
                    when (val user = result.user) {
                        is User.DoctorUser -> _loginEvent.value = LoginEvent.NavigateToDoctorDashboard(user)
                        is User.PatientUser -> _loginEvent.value = LoginEvent.NavigateToPatientDashboard(user)
                    }
                }
                is AuthResult.Error -> {
                    _loginEvent.value = LoginEvent.ShowError(result.message)
                }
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
