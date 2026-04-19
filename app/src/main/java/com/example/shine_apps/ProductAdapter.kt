package com.example.shine_apps

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(private var list: List<Product>, private val isWishlist: Boolean = false) :
    RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.productImage)
        val name: TextView = view.findViewById(R.id.productName)
        val price: TextView = view.findViewById(R.id.productPrice)
        val outStock: TextView = view.findViewById(R.id.outStock)
        val viewBtn: TextView = view.findViewById(R.id.viewBtn)
        val wishlistIcon: ImageView = view.findViewById(R.id.wishlistIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = list[position]

        holder.name.text = product.name
        holder.price.text = product.price
        
        // 🔹 Handle Image Loading
        if (product.isResource) {
            val resId = product.image?.toIntOrNull() ?: R.drawable.logo
            holder.image.setImageResource(resId)
        } else {
            product.image?.let {
                holder.image.setImageURI(Uri.parse(it))
            }
        }

        if (!product.stock) {
            holder.outStock.visibility = View.VISIBLE
        } else {
            holder.outStock.visibility = View.GONE
        }

        holder.viewBtn.setOnClickListener {
            val intent = Intent(holder.itemView.context, ProductDetailsActivity::class.java)
            intent.putExtra("PRODUCT_NAME", product.name)
            holder.itemView.context.startActivity(intent)
        }

        // 🔹 Wishlist Logic
        if (isWishlist) {
            holder.wishlistIcon.setImageResource(R.drawable.ic_stats) // Use a "remove" icon if available
        }

        holder.wishlistIcon.setOnClickListener {
            if (isWishlist) {
                ProductRepository.removeFromWishlist(product)
                list = ProductRepository.getWishlistItems()
                notifyDataSetChanged()
                Toast.makeText(holder.itemView.context, "Removed from Wishlist", Toast.LENGTH_SHORT).show()
            } else {
                ProductRepository.addToWishlist(product)
                Toast.makeText(holder.itemView.context, "Added to Wishlist", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}
