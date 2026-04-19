package com.example.shine_apps

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BraceletsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bracelets)

        val recycler = findViewById<RecyclerView>(R.id.braceletsRecycler)

        // 🔹 Get Products from Repository by Category
        val braceletsList = ProductRepository.getProductsByCategory("Bracelets")

        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = ProductAdapter(braceletsList)
    }
}
