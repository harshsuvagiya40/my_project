package com.example.shine_apps

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class AllProductsActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private var currentList: List<Product> = listOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_products)

        val title = findViewById<TextView>(R.id.title)
        val filterBtn = findViewById<ImageView>(R.id.filterBtn)
        recycler = findViewById(R.id.productRecycler)

        title.text = "< All Products..."
        title.setOnClickListener { finish() }

        // 🔹 Filter Logic
        filterBtn.setOnClickListener {
            showFilterDialog()
        }

        loadProducts()

        val bottomMenu = findViewById<BottomNavigationView>(R.id.bottomMenu)
        bottomMenu.setOnItemSelectedListener {
            when(it.itemId){
                R.id.menu_home -> {
                    finish()
                    true
                }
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
    }

    private fun loadProducts() {
        currentList = ProductRepository.getAllProducts()
        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = ProductAdapter(currentList)
    }

    private fun showFilterDialog() {
        val options = arrayOf("Price: Low to High", "Price: High to Low", "Category: Rings", "Category: Necklace", "Category: Earrings", "Category: Bracelets", "Clear Filter")
        AlertDialog.Builder(this)
            .setTitle("Filter Products")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> sortProductsByPrice(true)
                    1 -> sortProductsByPrice(false)
                    2 -> filterByCategory("Rings")
                    3 -> filterByCategory("Necklace")
                    4 -> filterByCategory("Earrings")
                    5 -> filterByCategory("Bracelets")
                    6 -> loadProducts()
                }
            }
            .show()
    }

    private fun sortProductsByPrice(lowToHigh: Boolean) {
        val sortedList = if (lowToHigh) {
            currentList.sortedBy { it.priceValue }
        } else {
            currentList.sortedByDescending { it.priceValue }
        }
        recycler.adapter = ProductAdapter(sortedList)
    }

    private fun filterByCategory(category: String) {
        val filteredList = ProductRepository.getProductsByCategory(category)
        if (filteredList.isEmpty()) {
            Toast.makeText(this, "No products found in $category", Toast.LENGTH_SHORT).show()
        }
        recycler.adapter = ProductAdapter(filteredList)
    }

    override fun onResume() {
        super.onResume()
        loadProducts()
    }
}
