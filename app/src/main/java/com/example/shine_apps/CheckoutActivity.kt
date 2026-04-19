package com.example.shine_apps

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val itemsRecycler = findViewById<RecyclerView>(R.id.rv_checkout_items)
        val subtotalTv = findViewById<TextView>(R.id.tv_checkout_subtotal)
        val totalTv = findViewById<TextView>(R.id.tv_checkout_total)
        val placeOrderBtn = findViewById<Button>(R.id.btn_place_order)
        val cancelBtn = findViewById<Button>(R.id.btn_cancel_checkout)

        val cartItems = ProductRepository.getCartItems()
        itemsRecycler.layoutManager = LinearLayoutManager(this)
        itemsRecycler.adapter = ProductAdapter(cartItems)

        var subtotal = 0
        cartItems.forEach { subtotal += it.priceValue }
        
        subtotalTv.text = "Rs.$subtotal"
        totalTv.text = "Rs.${subtotal + 40}" // Adding 40 for delivery

        placeOrderBtn.setOnClickListener {
            if (cartItems.isNotEmpty()) {
                cartItems.forEach { product ->
                    val order = Order(
                        product.name,
                        product.price,
                        product.image, // 🔹 Pass the image string directly
                        "Pending",
                        product.isResource // 🔹 Pass the resource flag
                    )
                    ProductRepository.placeOrder(order)
                }
                
                ProductRepository.clearCart()
                Toast.makeText(this, "Order Placed Successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        cancelBtn.setOnClickListener {
            Toast.makeText(this, "Checkout Cancelled", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
