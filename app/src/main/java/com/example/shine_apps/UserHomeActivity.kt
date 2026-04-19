package com.example.shine_apps

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class UserHomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_home)

        val ringsLayout = findViewById<LinearLayout>(R.id.ringsLayout)
        val necklaceLayout = findViewById<LinearLayout>(R.id.necklaceLayout)
        val earringsLayout = findViewById<LinearLayout>(R.id.earringsLayout)
        val braceletsLayout = findViewById<LinearLayout>(R.id.braceletsLayout)
        val viewAllProducts = findViewById<LinearLayout>(R.id.viewAllProducts)
        val searchEditText = findViewById<EditText>(R.id.searchEditText)
        val filterBtn = findViewById<ImageView>(R.id.filterBtn)

        ringsLayout.setOnClickListener {
            startActivity(Intent(this, RingsActivity::class.java))
        }

        necklaceLayout.setOnClickListener {
            startActivity(Intent(this, NecklaceActivity::class.java))
        }

        earringsLayout.setOnClickListener {
            startActivity(Intent(this, EarringsActivity::class.java))
        }

        braceletsLayout.setOnClickListener {
            startActivity(Intent(this, BraceletsActivity::class.java))
        }

        // 🔹 Navigate to All Products Page
        viewAllProducts.setOnClickListener {
            startActivity(Intent(this, AllProductsActivity::class.java))
        }

        // 🔹 Advanced Search Logic
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // In a real app, this would filter a list in a RecyclerView
                if (s.toString().isNotEmpty()) {
                    // Mock search feedback
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // 🔹 Filter Logic
        filterBtn.setOnClickListener {
            showFilterDialog()
        }

        val bottomMenu = findViewById<BottomNavigationView>(R.id.bottomMenu)
        bottomMenu.setOnItemSelectedListener {
            when(it.itemId){
                R.id.menu_home -> true
                R.id.menu_cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    true
                }
                R.id.menu_wishlist -> {
                    startActivity(Intent(this, WishlistActivity::class.java))
                    true
                }
                R.id.menu_orders -> {
                    startActivity(Intent(this, MyOrdersActivity::class.java))
                    true
                }
                R.id.menu_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }

        // Trigger a mock Deal Notification
        sendDealNotification()
    }

    private fun showFilterDialog() {
        val options = arrayOf("Price: Low to High", "Price: High to Low", "Category: Rings", "Category: Necklaces")
        AlertDialog.Builder(this)
            .setTitle("Filter Products")
            .setItems(options) { _, which ->
                Toast.makeText(this, "Filtering by: ${options[which]}", Toast.LENGTH_SHORT).show()
            }
            .show()
    }

    private fun sendDealNotification() {
        val channelId = "deals_channel"
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Product Deals", NotificationManager.IMPORTANCE_DEFAULT)
            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("Huge Price Drop! 🔥")
            .setContentText("Your favorite Silver Ring is now 20% OFF. Check it out!")
            .setSmallIcon(R.drawable.logo)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        notificationManager.notify(1, notification)
    }
}
