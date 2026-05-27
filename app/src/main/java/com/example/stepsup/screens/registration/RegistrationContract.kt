package com.example.stepsup.screens.registration

class RegistrationContract {
    interface View{
        fun showSuccessMessage()
        fun showPasswordMismatchMessage()
        fun showEmptyMessage()
        fun showLoginScreen()
    }

    interface Presenter{
        fun register(username: String, password: String, confirmpassword: String, email: String)
        fun login()
    }
}