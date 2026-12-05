# Hospital Appointment System

An Android application built with Kotlin, Material Design 3, ViewBinding, MVVM Architecture, and Firebase (Authentication & Cloud Firestore). It connects patients with doctors, allowing seamless doctor discovery, slot selection, appointment booking, and appointment management.

---

## 📱 Features & Highlights

### 1. 🏗️ MVVM Architecture & Clean Code
- **Model-View-ViewModel Pattern**: Separation of UI, business logic, and data layer.
- **Repository Layer**: Centralized `AuthRepository` managing authentication and registration logic.
- **State Management**: LiveData & Reactive UI observers for clean unidirectional data flow.
- **Type-Safe ViewBinding**: Elimination of `findViewById` across all Activities and Fragments.

### 2. 🔐 User Authentication & Role-Based Access
- **Dual User Roles**: Support for **Patient** and **Doctor** user types.
- **Firebase Authentication**: Secure email/password login and registration.
- **Registration Flow**: Dedicated fragments for Patient (`Patient_registration_Fragment`) and Doctor (`DoctorRagistrationFragement`) registration managed by `RegistrationViewModel`.
- **Firestore User Profiles**: Stored user details (Name, Email, Role, License Number, Phone, DOB, etc.) in Cloud Firestore.
- **Role Redirection**: Automatic routing upon login (`LoginViewModel`) to either Patient Dashboard or Doctor Dashboard based on user role.

### 3. 🏠 Patient Dashboard & Profile
- **Personalized Header**: Dynamic greeting displaying the patient's full name fetched via `PatientDashboardViewModel`.
- **Quick Action Banners**: One-tap access to Book Appointment, Medical Records, and Prescriptions.
- **Patient Profile**: Detailed profile screen ([ProfileActivity.kt](file:///D:/Hospital_Appointment_System/app/src/main/java/com/shivaminteractive/hospital_appointment_system/ProfileActivity.kt)) managed by `ProfileViewModel`.
- **Bottom Navigation**: Tab navigation between Dashboard, Appointments List, Chat, and Profile.

### 4. 👨‍⚕️ Doctor Discovery & Selection
- **Doctor List Screen**: Displays active doctors fetched in real-time from Firestore (`role == "doctor"`).
- **Custom Doctor Cards**: Displays doctor name, specialization, rating, and avatar.

### 5. 📅 Smart Appointment Scheduling
- **Dynamic Week Date Selector**: Generates horizontal week dates with active selection state.
- **Grid Time Slot Picker**: Provides grid-based time slots.
- **Double-Booking Prevention**: Automatically queries Firestore for booked slots under selected doctor & date, disabling reserved slots in real-time.
- **Consultation Type**: Toggle between **In-Clinic Visit** and **Video Consultation**.

### 6. 📋 All Appointments View
- **Patient Appointment History**: Lists all appointments for the logged-in patient with real-time status.

---

## 🛠️ Tech Stack & Architecture

- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel) + Repository Pattern
- **UI Framework**: Android XML Views, Material Design 3, ViewBinding
- **State Management**: LiveData & ViewModel
- **Backend Services**:
  - **Firebase Authentication**: Identity & session management
  - **Cloud Firestore**: Real-time NoSQL database
- **Build System**: Gradle Version Catalog (`libs.versions.toml`), AGP

---

## 📁 Project Structure

```text
com.shivaminteractive.hospital_appointment_system/
├── data/
│   ├── model/
│   │   └── User.kt                     # Data Models: PatientUser, DoctorUser, AuthResult
│   └── repository/
│       └── AuthRepository.kt           # Authentication & Registration Repository
├── ui/
│   ├── login/
│   │   └── LoginViewModel.kt           # Login ViewModel & Events
│   ├── registration/
│   │   └── RegistrationViewModel.kt    # Registration ViewModel & Tab State
│   ├── dashboard/
│   │   ├── PatientDashboardViewModel.kt
│   │   └── DoctorDashboardViewModel.kt
│   └── profile/
│       └── ProfileViewModel.kt         # Profile ViewModel
├── MainActivity.kt                     # Entry Screen
├── Login_Activity.kt                   # Login Activity
├── Registration_Actvity.kt             # Registration Container Activity
├── Patient_registration_Fragment.kt     # Patient Registration Form
├── DoctorRagistrationFragement.kt      # Doctor Registration Form
├── patient_dashboard_activity.kt       # Patient Shell Activity
├── ProfileActivity.kt                  # Patient Profile View
└── Doctor_DashBoard_Activity.kt        # Doctor Shell Activity
```

---

## 🚀 Running the Project

1. Clone the repository into Android Studio.
2. Ensure Firebase project is configured with `google-services.json` in the `app/` directory.
3. Sync Gradle project dependencies.
4. Build and run on an Android Emulator or physical device (API Level 24+).

---

## 🔮 Upcoming Features

- 💬 **Real-Time Patient-Doctor Chat**: Direct messaging system for post-appointment queries and consultations.
- 📄 **Digital Medical Records & Prescriptions**: Upload, store, and view PDF/Image prescriptions and diagnostic reports.
- 🔔 **Push Notifications**: Automated appointment reminders, status updates, and doctor confirmations via Firebase Cloud Messaging (FCM).
- 📹 **Video Consultation Integration**: In-app video calling support for remote medical consultations.
- 💳 **Payment Gateway Integration**: Secure online payment processing for appointment booking fees.
- 👤 **Profile Management**: Profile editing, avatar upload, and medical history updates for both Patients and Doctors.

---

## 👨‍💻 Author

Developed with ❤️ by **Shivam**

- **Project**: Hospital Appointment System

---

## 🙏 Thank You!

Thank you for exploring the **Hospital Appointment System** project! We appreciate your interest and support. If you have any suggestions or feedback, feel free to reach out. Happy coding!
