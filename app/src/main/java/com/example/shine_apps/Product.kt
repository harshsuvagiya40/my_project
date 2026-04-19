package com.example.shine_apps

data class Product(
    val name: String,
    val price: String,
    val image: String?, // Stores Uri string or resource ID string
    val isResource: Boolean = true,
    val stock: Boolean = true,
    val category: String = "General",
    val priceValue: Int = 0
)
