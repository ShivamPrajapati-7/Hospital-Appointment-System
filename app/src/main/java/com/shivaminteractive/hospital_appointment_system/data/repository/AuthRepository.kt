package com.shivaminteractive.hospital_appointment_system.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.shivaminteractive.hospital_appointment_system.data.model.AuthResult
import com.shivaminteractive.hospital_appointment_system.data.model.User

interface AuthRepository {
    fun login(
        emailOrUsername: String,
        password: String,
        onResult: (AuthResult) -> Unit
    )
    fun registerPatient(
        fullname: String,
        gender: String,
        email: String,
        phoneNumber: String,
        bloodGroup: String,
        password: String,
        dob: String = "",
        address: String = "",
        onResult: (AuthResult) -> Unit
    )
    fun registerDoctor(
        fullname: String,
        email: String,
        phoneNumber: String,
        dob: String,
        licence: String,
        specialization: String,
        gender: String,
        password: String,
        onResult: (AuthResult) -> Unit
    )
}

class AuthRepositoryImpl(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) : AuthRepository {

    private val docDefUser = "doctor"
    private val patDefUser = "patient"
    private val defPass = "admin"

    override fun login(
        emailOrUsername: String,
        password: String,
        onResult: (AuthResult) -> Unit
    ) {
        val emailClean = emailOrUsername.trim()

        // Fallback for default local test credentials
        if (emailClean == docDefUser && password == defPass) {
            onResult(
                AuthResult.Success(
                    User.DoctorUser(
                        uid = "def_doc_uid",
                        fullname = "Dr. Default",
                        email = docDefUser,
                        specialization = "General Physician"
                    )
                )
            )
            return
        }
        if (emailClean == patDefUser && password == defPass) {
            onResult(
                AuthResult.Success(
                    User.PatientUser(
                        uid = "def_pat_uid",
                        fullname = "Default Patient",
                        email = patDefUser,
                        phoneNumber = "1234567890",
                        gender = "Male",
                        bloodGroup = "O+"
                    )
                )
            )
            return
        }

        // Firebase Auth login
        auth.signInWithEmailAndPassword(emailClean, password)
            .addOnSuccessListener { authResult ->
                val uid = authResult.user?.uid
                if (uid == null) {
                    onResult(AuthResult.Error("Failed to get user ID"))
                    return@addOnSuccessListener
                }

                db.collection("users").document(uid).get()
                    .addOnSuccessListener { doc ->
                        val role = doc.getString("role") ?: "patient"
                        if (role == "doctor") {
                            val name = doc.getString("name") ?: doc.getString("fullname") ?: "Doctor"
                            val email = doc.getString("email") ?: emailClean
                            val spec = doc.getString("spec") ?: doc.getString("specialization") ?: ""
                            onResult(AuthResult.Success(User.DoctorUser(uid, name, email, spec)))
                        } else {
                            val name = doc.getString("fullname") ?: doc.getString("name") ?: "Patient"
                            val email = doc.getString("email") ?: emailClean
                            val phone = doc.getString("phoneNumber") ?: doc.getString("phone") ?: ""
                            val gender = doc.getString("gender") ?: ""
                            val bloodGroup = doc.getString("bloodgroup") ?: doc.getString("BloodGroup") ?: ""
                            val dob = doc.getString("date_of_birth") ?: doc.getString("dob") ?: ""
                            onResult(AuthResult.Success(User.PatientUser(uid, name, email, phone, gender, bloodGroup, dob)))
                        }
                    }
                    .addOnFailureListener { fail ->
                        onResult(AuthResult.Error(fail.message ?: "Failed to fetch user details"))
                    }
            }
            .addOnFailureListener { fail ->
                onResult(AuthResult.Error(fail.message ?: "Incorrect Credentials"))
            }
    }

    override fun registerPatient(
        fullname: String,
        gender: String,
        email: String,
        phoneNumber: String,
        bloodGroup: String,
        password: String,
        dob: String,
        address: String,
        onResult: (AuthResult) -> Unit
    ) {
        val emailClean = email.trim()
        val passClean = password.trim()

        auth.createUserWithEmailAndPassword(emailClean, passClean)
            .addOnSuccessListener { authResult ->
                val uid = authResult.user?.uid
                if (uid == null) {
                    onResult(AuthResult.Error("Failed to create user account"))
                    return@addOnSuccessListener
                }

                val patientData = hashMapOf(
                    "fullname" to fullname,
                    "email" to emailClean,
                    "phoneNumber" to phoneNumber,
                    "date_of_birth" to dob,
                    "bloodgroup" to bloodGroup,
                    "gender" to gender,
                    "Address" to address,
                    "role" to "patient"
                )

                db.collection("users").document(uid).set(patientData)
                    .addOnSuccessListener {
                        onResult(
                            AuthResult.Success(
                                User.PatientUser(
                                    uid = uid,
                                    fullname = fullname,
                                    email = emailClean,
                                    phoneNumber = phoneNumber,
                                    gender = gender,
                                    bloodGroup = bloodGroup,
                                    dob = dob
                                )
                            )
                        )
                    }
                    .addOnFailureListener { fail ->
                        onResult(AuthResult.Error("Firestore: ${fail.message}"))
                    }
            }
            .addOnFailureListener { fail ->
                onResult(AuthResult.Error("FirebaseAuth: ${fail.message}"))
            }
    }

    override fun registerDoctor(
        fullname: String,
        email: String,
        phoneNumber: String,
        dob: String,
        licence: String,
        specialization: String,
        gender: String,
        password: String,
        onResult: (AuthResult) -> Unit
    ) {
        val emailClean = email.trim()
        val passClean = password.trim()

        auth.createUserWithEmailAndPassword(emailClean, passClean)
            .addOnSuccessListener { authResult ->
                val uid = authResult.user?.uid
                if (uid == null) {
                    onResult(AuthResult.Error("Failed to create doctor account"))
                    return@addOnSuccessListener
                }

                val doctorData = hashMapOf(
                    "name" to fullname,
                    "email" to emailClean,
                    "phone" to phoneNumber,
                    "dob" to dob,
                    "licence" to licence,
                    "spec" to specialization,
                    "gender" to gender,
                    "role" to "doctor"
                )

                db.collection("users").document(uid).set(doctorData)
                    .addOnSuccessListener {
                        onResult(
                            AuthResult.Success(
                                User.DoctorUser(
                                    uid = uid,
                                    fullname = fullname,
                                    email = emailClean,
                                    specialization = specialization
                                )
                            )
                        )
                    }
                    .addOnFailureListener { fail ->
                        onResult(AuthResult.Error("Firestore: ${fail.message}"))
                    }
            }
            .addOnFailureListener { fail ->
                onResult(AuthResult.Error("FirebaseAuth: ${fail.message}"))
            }
    }
}
