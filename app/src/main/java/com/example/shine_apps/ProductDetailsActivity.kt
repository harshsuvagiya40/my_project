package com.example.shine_apps

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)

        val productName = intent.getStringExtra("PRODUCT_NAME")
        val product = ProductRepository.getAllProducts().find { it.name == productName }

        val nameTv = findViewById<TextView>(R.id.detailName)
        val priceTv = findViewById<TextView>(R.id.detailPrice)
        val imageIv = findViewById<ImageView>(R.id.detailImage)
        val cartBtn = findViewById<Button>(R.id.addCartBtn)
        val backBtn = findViewById<TextView>(R.id.backBtn)

        product?.let {
            nameTv.text = it.name
            priceTv.text = it.price
            
            if (it.isResource) {
                val resId = it.image?.toIntOrNull() ?: R.drawable.logo
                imageIv.setImageResource(resId)
            } else {
                it.image?.let { uri ->
                    imageIv.setImageURI(Uri.parse(uri))
                }
            }
        }

        cartBtn.setOnClickListener {
            product?.let {
                ProductRepository.addToCart(it)
                Toast.makeText(this, "Added to Cart", Toast.LENGTH_SHORT).show()
            }
        }

        backBtn.setOnClickListener {
            finish()
        }
    }
}
