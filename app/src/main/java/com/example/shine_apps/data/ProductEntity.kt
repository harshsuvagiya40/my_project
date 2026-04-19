package com.example.shine_apps.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: String,
    val image: String?, // Stores Uri string or resource ID string
    val isResource: Boolean = true,
    val stock: Boolean = true,
    val category: String = "General",
    val priceValue: Int = 0
)
