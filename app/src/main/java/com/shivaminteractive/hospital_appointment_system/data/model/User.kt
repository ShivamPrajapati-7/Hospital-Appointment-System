package com.shivaminteractive.hospital_appointment_system.data.model

enum class UserRole {
    PATIENT,
    DOCTOR,
    UNKNOWN
}

sealed class User(
    open val uid: String,
    open val username: String,
    open val role: UserRole
) {
    data class PatientUser(
        override val uid: String,
        val fullname: String,
        val email: String,
        val phoneNumber: String,
        val gender: String,
        val bloodGroup: String,
        val dob: String = ""
    ) : User(uid, email, UserRole.PATIENT)

    data class DoctorUser(
        override val uid: String,
        val fullname: String,
        val email: String,
        val specialization: String = ""
    ) : User(uid, email, UserRole.DOCTOR)
}

sealed class AuthResult {
    data class Success(val user: User) : AuthResult()
    data class Error(val message: String) : AuthResult()
}
