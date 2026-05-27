package com.example.stepsup.screens.registration

import android.app.Activity

class RegistrationPresenter(
    private val view: RegistrationContract.View,
    private val model: RegistrationModel
) : RegistrationContract.Presenter{
    override fun register(
        username: String,
        password: String,
        confirmpassword: String,
        email: String
    ) {
        // Basic validation
        if (model.checkFields(username,password,confirmpassword,email)) {
            if(model.validatePasswordInput(password,confirmpassword)){
                model.saveData(username,password,email)
                view.showSuccessMessage()
                view.showLoginScreen()
            }else{
                view.showPasswordMismatchMessage()
            }
        }else{
            view.showEmptyMessage()
        }

    }

    override fun login() {
        view.showLoginScreen()
    }
}