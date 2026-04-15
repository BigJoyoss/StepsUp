package com.example.stepsup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class RegistrationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registration)

        val etUsername = findViewById<EditText>(R.id.etRegUsername)
        val etPassword = findViewById<EditText>(R.id.etRegPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etRegConfirmPassword)
        val etEmail = findViewById<EditText>(R.id.etRegEmail)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnLogin = findViewById<Button>(R.id.btnBackToLogin)

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val cpassword = etConfirmPassword.text.toString().trim()
            val email = etEmail.text.toString().trim()

            // Basic validation
            if (username.isEmpty() || password.isEmpty() || cpassword.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // check if password and confirm password input matches
            if (!password.equals(cpassword)){
                Toast.makeText(this, "Passwords does not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val prefs = getSharedPreferences("stepsup_prefs", MODE_PRIVATE)
            val editor = prefs.edit()
            editor.putString("USERNAME", username)
            editor.putString("PASSWORD", password)
            editor.putString("EMAIL", email)
            editor.putInt("STREAK", 0)
            editor.putInt("STEP_GOAL", 0)
            editor.putInt("CURRENT_STEPS", 0)
            editor.apply()

            Toast.makeText(this, "Account created! Please login.", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

    }
}
