package com.example.pract15_1_panarin

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageButton
import androidx.cardview.widget.CardView
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class profile : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        drawerLayout = findViewById(R.id.drawerLayout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        val btnMenu = findViewById<AppCompatImageButton>(R.id.btnMenu)
        val imageLogo = findViewById<AppCompatImageButton>(R.id.imageLogo)
        val btnExit = findViewById<TextView>(R.id.btnExit)

        btnMenu.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        imageLogo.setOnClickListener {
            val i = Intent(this, main_activity::class.java)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(i)
            finish()
        }

        btnExit.setOnClickListener {
            val i = Intent(this, activity_login::class.java)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(i)
            finish()
        }

        val navHome = findViewById<AppCompatImageButton>(R.id.navHome)
        val navSound = findViewById<AppCompatImageButton>(R.id.navSound)
        val navProfile = findViewById<AppCompatImageButton>(R.id.navProfile)

        navHome.setOnClickListener {
            val i = Intent(this, main_activity::class.java)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(i)
            finish()
        }
        navSound.setOnClickListener {
            Toast.makeText(this, "Звуки (скоро)", Toast.LENGTH_SHORT).show()
        }
        navProfile.setOnClickListener { }

        val btnAdd = findViewById<CardView>(R.id.btnAdd)
        btnAdd.setOnClickListener {
            Toast.makeText(this, "Добавить новую сессию", Toast.LENGTH_SHORT).show()
        }

        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val i = Intent(this, main_activity::class.java)
                    i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    startActivity(i)
                    finish()
                }
                R.id.nav_profile -> {
                    drawerLayout.closeDrawer(GravityCompat.START)
                }
                R.id.nav_sound -> {
                    Toast.makeText(this, "Звуки (скоро)", Toast.LENGTH_SHORT).show()
                    drawerLayout.closeDrawer(GravityCompat.START)
                }
                R.id.nav_exit -> {
                    val i = Intent(this, activity_login::class.java)
                    i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
                    startActivity(i)
                    finish()
                }
            }
            true
        }
    }

    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}