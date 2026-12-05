package com.shivaminteractive.hospital_appointment_system.data.repository

import com.shivaminteractive.hospital_appointment_system.data.model.AuthResult
import com.shivaminteractive.hospital_appointment_system.data.model.User

interface AuthRepository {
    fun login(emailOrUsername: String, password: String): AuthResult
    fun registerPatient(
        fullname: String,
        gender: String,
        email: String,
        phoneNumber: String,
        bloodGroup: String
    ): AuthResult
}

class AuthRepositoryImpl : AuthRepository {
    private val docDefUser = "doctor"
    private val patDefUser = "patient"
    private val defPass = "admin"

    override fun login(emailOrUsername: String, password: String): AuthResult {
        return when {
            emailOrUsername.trim() == docDefUser && password == defPass -> {
                AuthResult.Success(
                    User.DoctorUser(
                        fullname = "Dr. Default",
                        email = docDefUser,
                        specialization = "General Physician"
                    )
                )
            }
            emailOrUsername.trim() == patDefUser && password == defPass -> {
                AuthResult.Success(
                    User.PatientUser(
                        fullname = "Default Patient",
                        email = patDefUser,
                        phoneNumber = "1234567890",
                        gender = "Male",
                        bloodGroup = "O+"
                    )
                )
            }
            else -> AuthResult.Error("Incorrect Credentials")
        }
    }

    override fun registerPatient(
        fullname: String,
        gender: String,
        email: String,
        phoneNumber: String,
        bloodGroup: String
    ): AuthResult {
        if (fullname.isBlank() || email.isBlank()) {
            return AuthResult.Error("Name and Email are required.")
        }
        val patient = User.PatientUser(
            fullname = fullname,
            email = email,
            phoneNumber = phoneNumber,
            gender = gender,
            bloodGroup = bloodGroup
        )
        return AuthResult.Success(patient)
    }
}
