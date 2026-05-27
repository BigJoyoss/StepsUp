package com.example.stepsup.utils

import android.app.Activity
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

fun Activity.getEditTextValue(id: Int): String {
    return findViewById<EditText>(id).text.toString()
}

fun Activity.toast(message: String){
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
fun Activity.setTextColor(txt: TextView, hexCode: String){
    return txt.setTextColor(android.graphics.Color.parseColor(hexCode))
}

fun Activity.setBackgroundColor(box: LinearLayout, background: Int){
    return box.setBackgroundResource(background)
}