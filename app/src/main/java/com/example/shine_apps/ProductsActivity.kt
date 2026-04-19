package com.example.shine_apps

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_products)

        val recycler = findViewById<RecyclerView>(R.id.productRecycler)

        // 🔹 Get all products from Repository (including those added by Admin)
        val allProducts = ProductRepository.getAllProducts()

        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = ProductAdapter(allProducts)
    }

    override fun onResume() {
        super.onResume()
        // Refresh list when returning to this activity in case new products were added
        val recycler = findViewById<RecyclerView>(R.id.productRecycler)
        recycler.adapter = ProductAdapter(ProductRepository.getAllProducts())
    }
}
