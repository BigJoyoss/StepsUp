package com.example.stepsup.screens.login

import android.app.Activity
import android.content.Intent
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.stepsup.screens.dashboard.DashboardActivity
import com.example.stepsup.utils.toast

class LoginPresenter(
    private val view: LoginContract.View,
    private val model: LoginModel
): LoginContract.Presenter{
    override fun login(username: String, password: String) {
        // Basic validation
        if(model.checkFields(username,password)){
            if (model.validateCredentials(username,password)) {
                view.showSuccessMessage()
                view.showDashboardScreen()
            }else{
                view.showInvalidCredentialsMessage()
            }
        }else{
            view.showEmptyMessage()
        }

    }

    override fun register() {
        view.showRegisterScreen()
    }

}