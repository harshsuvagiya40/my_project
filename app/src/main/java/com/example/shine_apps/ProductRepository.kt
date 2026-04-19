package com.example.shine_apps

object ProductRepository {
    private val products = mutableListOf<Product>()
    private val cartItems = mutableListOf<Product>()
    private val wishlistItems = mutableListOf<Product>()
    private val orders = mutableListOf<Order>()

    fun addProduct(product: Product) {
        products.add(product)
    }

    fun getProductsByCategory(category: String): List<Product> {
        return products.filter { it.category.equals(category, ignoreCase = true) }
    }
    
    fun getAllProducts(): List<Product> {
        return products
    }

    fun addToCart(product: Product) {
        cartItems.add(product)
    }

    fun removeFromCart(product: Product) {
        cartItems.remove(product)
    }

    fun getCartItems(): List<Product> {
        return cartItems
    }

    fun clearCart() {
        cartItems.clear()
    }

    fun addToWishlist(product: Product) {
        if (!wishlistItems.contains(product)) {
            wishlistItems.add(product)
        }
    }

    fun removeFromWishlist(product: Product) {
        wishlistItems.remove(product)
    }

    fun getWishlistItems(): List<Product> {
        return wishlistItems
    }

    fun placeOrder(order: Order) {
        orders.add(order)
    }

    fun getOrders(): List<Order> {
        return orders
    }
}
