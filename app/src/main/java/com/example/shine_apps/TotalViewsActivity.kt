package com.example.shine_apps


import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TotalViewsActivity : AppCompatActivity() {

    lateinit var logout: TextView
    lateinit var back: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_total_views)

        logout = findViewById(R.id.logoutBtn)
        back = findViewById(R.id.backBtn)

        logout.setOnClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            finish()
        }

        back.setOnClickListener {
            finish()
        }
    }
}