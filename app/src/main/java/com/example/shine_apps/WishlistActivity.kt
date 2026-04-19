package com.example.shine_apps

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class WishlistActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wishlist)

        val title = findViewById<TextView>(R.id.title)
        title.setOnClickListener { finish() }

        updateWishlist()
    }

    private fun updateWishlist() {
        val recycler = findViewById<RecyclerView>(R.id.wishlistRecycler)
        val emptyState = findViewById<TextView>(R.id.emptyState)

        // 🔹 Get only user added wishlist items from Repository
        val wishlist = ProductRepository.getWishlistItems()

        if (wishlist.isEmpty()) {
            emptyState.visibility = View.VISIBLE
            recycler.visibility = View.GONE
        } else {
            emptyState.visibility = View.GONE
            recycler.visibility = View.VISIBLE
            recycler.layoutManager = GridLayoutManager(this, 2)
            recycler.adapter = ProductAdapter(wishlist, isWishlist = true)
        }
    }

    override fun onResume() {
        super.onResume()
        updateWishlist()
    }
}
