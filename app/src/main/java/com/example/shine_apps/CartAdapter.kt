package com.example.shine_apps

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(private val list: List<Product>, private val onUpdate: () -> Unit) :
    RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.cartImage)
        val name: TextView = view.findViewById(R.id.cartName)
        val price: TextView = view.findViewById(R.id.cartPrice)
        val qtyText: TextView = view.findViewById(R.id.qtyText)
        val minusBtn: Button = view.findViewById(R.id.minusBtn)
        val plusBtn: Button = view.findViewById(R.id.plusBtn)
        val removeBtn: TextView = view.findViewById(R.id.removeBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cart_item, parent, false)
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

        var qty = 1
        holder.qtyText.text = qty.toString()

        holder.plusBtn.setOnClickListener {
            qty++
            holder.qtyText.text = qty.toString()
            // In a real app, you'd update price/total here
        }

        holder.minusBtn.setOnClickListener {
            if (qty > 1) {
                qty--
                holder.qtyText.text = qty.toString()
            }
        }

        holder.removeBtn.setOnClickListener {
            ProductRepository.removeFromCart(product)
            onUpdate() // Call callback to refresh CartActivity UI
            Toast.makeText(holder.itemView.context, "Removed from cart", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}
