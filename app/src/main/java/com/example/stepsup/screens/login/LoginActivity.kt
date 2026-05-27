package com.example.stepsup.screens.login

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.stepsup.screens.dashboard.DashboardActivity
import com.example.stepsup.R
import com.example.stepsup.app.CustomApp
import com.example.stepsup.screens.registration.RegistrationActivity
import com.example.stepsup.utils.getEditTextValue
import com.example.stepsup.utils.toast


class LoginActivity : Activity(), LoginContract.View {
    private lateinit var loginPresenter: LoginPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        loginPresenter = LoginPresenter(this, LoginModel(application as CustomApp))

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnGoToRegister)

        btnLogin.setOnClickListener {
            val username = getEditTextValue(R.id.etUsername)
            val password = getEditTextValue(R.id.etPassword)
            loginPresenter.login(username,password)
            return@setOnClickListener
        }

        btnRegister.setOnClickListener {
            loginPresenter.register()
        }

    }

    override fun showSuccessMessage() {
        toast("Successful Login")
    }

    override fun showInvalidCredentialsMessage() {
        toast("Invalid Credentials")
    }

    override fun showEmptyMessage() {
        toast("Please fill in all fields")
    }

    override fun showDashboardScreen() {
        val intent = Intent(this, DashboardActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun showRegisterScreen() {
        val intent = Intent(this, RegistrationActivity::class.java)
        startActivity(intent)
        finish()
    }
}
