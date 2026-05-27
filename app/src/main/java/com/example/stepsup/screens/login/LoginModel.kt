package com.example.stepsup.screens.login

import com.example.stepsup.app.CustomApp

class LoginModel(private val app: CustomApp) {
    fun checkFields(username: String,password: String): Boolean{
        if(username.isNullOrEmpty() || password.isNullOrEmpty()){
            return false
        }else{
            return true
        }
    }
    fun validateCredentials(username: String, password: String): Boolean {
        return username.equals(app.registeredUser.username, false) && password.equals(app.registeredUser.password)
    }
}