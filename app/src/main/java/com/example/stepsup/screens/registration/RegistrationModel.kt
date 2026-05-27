package com.example.stepsup.screens.registration

import com.example.stepsup.Data.Achievements
import com.example.stepsup.Data.Stats
import com.example.stepsup.Data.User
import com.example.stepsup.app.CustomApp

class RegistrationModel(private val app: CustomApp) {

    fun checkFields(username: String,password: String, cpassword: String, email: String): Boolean{
        if(username.isNullOrEmpty() || password.isNullOrEmpty() || cpassword.isNullOrEmpty() || email.isNullOrEmpty()){
            return false
        }else{
            return true
        }
    }
    fun validatePasswordInput(password: String, cpassword: String): Boolean {
        if(password.equals(cpassword)){
            return true
        }else{
            return false
        }
    }

    fun saveData(username: String, password: String, email: String) {
        app.registeredUser = User(username,password,email)
        app.stats = Stats(0,10000,30)
        app.achvmnts = Achievements(false,false,false,false,false)
    }
}