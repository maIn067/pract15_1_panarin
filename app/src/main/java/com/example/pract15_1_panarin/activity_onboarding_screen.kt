package com.example.pract15_1_panarin

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity


class activity_onboarding_screen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding_screen)
    }

    fun Login(view: View?) {
        val intent = Intent(this, activity_login::class.java)
        startActivity(intent)
    }
}