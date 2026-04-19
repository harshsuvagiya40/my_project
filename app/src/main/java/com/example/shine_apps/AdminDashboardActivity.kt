package com.example.shine_apps


import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class AdminDashboardActivity : AppCompatActivity() {

    lateinit var products: LinearLayout
    lateinit var orders: LinearLayout
    lateinit var logout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        products = findViewById(R.id.manageProducts)
        orders = findViewById(R.id.manageOrders)
        logout = findViewById(R.id.logout)

        products.setOnClickListener {
            startActivity(Intent(this, ManageProductsActivity::class.java))
        }

        orders.setOnClickListener {
            startActivity(Intent(this, MyOrdersActivity::class.java))
        }

        logout.setOnClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            finish()
        }
    }
}
