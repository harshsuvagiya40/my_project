package com.example.shine_apps

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class NecklaceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_products)

        val recycler = findViewById<RecyclerView>(R.id.productRecycler)

        // 🔹 Get Products from Repository by Category
        val necklaceList = ProductRepository.getProductsByCategory("Necklace")

        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = ProductAdapter(necklaceList)
    }
}
