package com.example.shine_apps

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Splash delay 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({

            // Navigate to Login Activity after splash screen
            startActivity(Intent(this, UserLoginActivity::class.java))
            finish()

        }, 3000)
    }
}
