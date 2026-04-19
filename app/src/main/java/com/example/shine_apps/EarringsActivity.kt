package com.example.shine_apps

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class EarringsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_earrings)

        val recycler = findViewById<RecyclerView>(R.id.earringsRecycler)

        // 🔹 Get Products from Repository by Category
        val earringsList = ProductRepository.getProductsByCategory("Earrings")

        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = ProductAdapter(earringsList)
    }
}
