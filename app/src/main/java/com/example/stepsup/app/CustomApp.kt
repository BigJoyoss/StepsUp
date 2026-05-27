package com.example.stepsup.app

import android.app.Activity
import android.app.Application
import android.util.Log
import com.example.stepsup.Data.Achievements
import com.example.stepsup.Data.Stats
import com.example.stepsup.Data.User

class CustomApp : Application() {

    val user = "custom"
    val pass = "custom"

    var registeredUser = User()
    var stats = Stats()
    var achvmnts = Achievements()
    override fun onCreate() {
        super.onCreate()
        Log.e("Custom App", "onCreate is called!")
    }
}