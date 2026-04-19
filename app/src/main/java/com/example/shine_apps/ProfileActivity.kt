package com.example.shine_apps

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val profileBack = findViewById<TextView>(R.id.title)
        profileBack.setOnClickListener {
            finish()
        }

        val bottomMenu = findViewById<BottomNavigationView>(R.id.bottomMenu)
        bottomMenu.selectedItemId = R.id.menu_profile

        bottomMenu.setOnItemSelectedListener {
            when(it.itemId){
                R.id.menu_home -> {
                    startActivity(Intent(this, UserHomeActivity::class.java))
                    finish()
                    true
                }
                R.id.menu_cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    finish()
                    true
                }
                R.id.menu_wishlist -> {
                    startActivity(Intent(this, WishlistActivity::class.java))
                    finish()
                    true
                }
                R.id.menu_orders -> {
                    startActivity(Intent(this, MyOrdersActivity::class.java))
                    finish()
                    true
                }
                R.id.menu_profile -> true
                else -> false
            }
        }
    }
}
