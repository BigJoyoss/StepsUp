package com.example.stepsup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout

class LoginActivity : AppCompatActivity() {
    private val admin = "joyos"
    private val adminpass = "123"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnGoToRegister)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Basic validation
            if (username.isEmpty() || password.isEmpty()) {
                etUsername.error = "Input User"
                etPassword.error = "Input Password"
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if(admin.equals(username) && adminpass.equals(password)){
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
                finish()
                return@setOnClickListener
            }

            // Take registered username and password
            val prefs = getSharedPreferences("stepsup_prefs", MODE_PRIVATE)
            val user = prefs.getString("USERNAME",null)
            val pass = prefs.getString("PASSWORD",null)

            // Checking if account exist
            if (user == null || pass == null) {
                etUsername.error = "Account does no exist"
                etPassword.error = "Account does no exist"
                return@setOnClickListener
            }

            if (!user.equals(username) || !pass.equals(password)) {
                etUsername.error = "Invalid User or Password"
                etPassword.error = "Invalid User or Password"
                return@setOnClickListener
            }

            // Go to Dashboard
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnRegister.setOnClickListener {
            val intent = Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
            finish()
        }

    }
}
