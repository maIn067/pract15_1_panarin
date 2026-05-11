package com.example.pract15_1_panarin

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity


class activity_login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
    }

    fun signin(view: View?) {
        val intent = Intent(this, main_activity::class.java)
        startActivity(intent)
        finish()
    }
}