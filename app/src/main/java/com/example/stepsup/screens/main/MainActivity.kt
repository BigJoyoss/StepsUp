package com.example.stepsup.screens.main

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.example.stepsup.R
import com.example.stepsup.screens.login.LoginActivity

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}