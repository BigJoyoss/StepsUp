package com.example.stepsup.screens.login

class LoginContract {
    interface View{
        fun showSuccessMessage()
        fun showInvalidCredentialsMessage()
        fun showEmptyMessage()
        fun showDashboardScreen()
        fun showRegisterScreen()
    }

    interface Presenter{
        fun login(username: String, password: String)
        fun register()
    }
}