package com.example.shine_apps

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class OrderAdapter(private val list: List<Order>) :
    RecyclerView.Adapter<OrderAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.orderImage)
        val name: TextView = view.findViewById(R.id.orderName)
        val price: TextView = view.findViewById(R.id.orderPrice)
        val status: TextView = view.findViewById(R.id.orderStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.order_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val order = list[position]

        holder.name.text = order.name
        holder.price.text = order.price
        holder.status.text = order.status

        // 🔹 Corrected Image Loading for Orders
        if (order.isResource) {
            val resId = order.image?.toIntOrNull() ?: R.drawable.logo
            holder.image.setImageResource(resId)
        } else {
            order.image?.let {
                holder.image.setImageURI(Uri.parse(it))
            }
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}
