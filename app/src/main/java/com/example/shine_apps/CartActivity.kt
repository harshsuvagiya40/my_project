package com.example.shine_apps

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var subTotalTv: TextView
    private lateinit var totalPriceTv: TextView
    private lateinit var emptyState: TextView
    private lateinit var cartRecycler: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        cartRecycler = findViewById(R.id.cartRecycler)
        val checkoutBtn = findViewById<Button>(R.id.checkoutBtn)
        subTotalTv = findViewById(R.id.subTotal)
        totalPriceTv = findViewById(R.id.totalPrice)
        emptyState = findViewById(R.id.emptyState)

        updateCartUI()

        checkoutBtn.setOnClickListener {
            if (ProductRepository.getCartItems().isNotEmpty()) {
                startActivity(Intent(this, CheckoutActivity::class.java))
            } else {
                Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateCartUI() {
        val cartItems = ProductRepository.getCartItems()

        if (cartItems.isEmpty()) {
            emptyState.visibility = View.VISIBLE
            cartRecycler.visibility = View.GONE
            subTotalTv.text = "Sub Total : Rs.0"
            totalPriceTv.text = "Total : Rs.0"
        } else {
            emptyState.visibility = View.GONE
            cartRecycler.visibility = View.VISIBLE
            cartRecycler.layoutManager = LinearLayoutManager(this)
            cartRecycler.adapter = CartAdapter(cartItems) {
                updateCartUI() // Refresh UI when item is removed
            }

            var total = 0
            cartItems.forEach { total += it.priceValue }
            subTotalTv.text = "Sub Total : Rs.$total"
            totalPriceTv.text = "Total : Rs.$total"
        }
    }

    override fun onResume() {
        super.onResume()
        updateCartUI()
    }
}
