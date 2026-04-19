package com.example.shine_apps

data class Order(
    val name: String,
    val price: String,
    val image: String?, // 🔹 Changed to String? to support URI strings
    val status: String,
    val isResource: Boolean = true // 🔹 Added to track if it's a drawable resource or URI
)
