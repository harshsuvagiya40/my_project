package com.example.shine_apps

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MyOrdersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_orders)

        val backBtn = findViewById<TextView>(R.id.title)
        val recycler = findViewById<RecyclerView>(R.id.ordersRecycler)

        val orders = ProductRepository.getOrders()

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = OrderAdapter(orders)

        backBtn?.setOnClickListener {
            finish()
        }
    }
}
