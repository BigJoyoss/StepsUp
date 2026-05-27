package com.example.stepsup.screens.registration

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.example.stepsup.R
import com.example.stepsup.app.CustomApp
import com.example.stepsup.screens.login.LoginActivity
import com.example.stepsup.utils.getEditTextValue
import com.example.stepsup.utils.toast

class RegistrationActivity : Activity(), RegistrationContract.View {
    private lateinit var registrationPresenter: RegistrationPresenter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)
        registrationPresenter = RegistrationPresenter(this, RegistrationModel(application as CustomApp))
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnLogin = findViewById<Button>(R.id.btnBackToLogin)

        btnRegister.setOnClickListener {
            val username = getEditTextValue(R.id.etRegUsername)
            val password = getEditTextValue(R.id.etRegPassword)
            val cpassword = getEditTextValue(R.id.etRegConfirmPassword)
            val email = getEditTextValue(R.id.etRegEmail)
            registrationPresenter.register(username,password,cpassword,email)
        }

        btnLogin.setOnClickListener {
            registrationPresenter.login()
        }

    }

    override fun showSuccessMessage() {
        toast("Account created! Please login.")
    }

    override fun showPasswordMismatchMessage() {
        toast("Passwords does not match")
    }

    override fun showEmptyMessage() {
        toast("Please fill in all fields")
    }

    override fun showLoginScreen() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
