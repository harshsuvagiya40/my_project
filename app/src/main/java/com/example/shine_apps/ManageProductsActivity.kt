package com.example.shine_apps

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ManageProductsActivity : AppCompatActivity() {

    lateinit var categoryInput: EditText
    lateinit var addCategoryBtn: Button
    lateinit var categorySpinner: Spinner
    lateinit var productName: EditText
    lateinit var productPrice: EditText
    lateinit var uploadImageBtn: Button
    lateinit var addProductBtn: Button
    lateinit var adminProductRecycler: RecyclerView

    var imageUri: Uri? = null
    val categories = mutableListOf("Rings", "Necklace", "Earrings", "Bracelets")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manage_products)

        categoryInput = findViewById(R.id.categoryInput)
        addCategoryBtn = findViewById(R.id.addCategoryBtn)
        categorySpinner = findViewById(R.id.categorySpinner)
        productName = findViewById(R.id.productName)
        productPrice = findViewById(R.id.productPrice)
        uploadImageBtn = findViewById(R.id.uploadImageBtn)
        addProductBtn = findViewById(R.id.addProductBtn)
        adminProductRecycler = findViewById(R.id.adminProductRecycler)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)
        categorySpinner.adapter = adapter

        adminProductRecycler.layoutManager = LinearLayoutManager(this)
        updateProductList()

        addCategoryBtn.setOnClickListener {
            val category = categoryInput.text.toString()
            if (category.isNotEmpty()) {
                categories.add(category)
                adapter.notifyDataSetChanged()
                categoryInput.text.clear()
                Toast.makeText(this, "Category Added", Toast.LENGTH_SHORT).show()
            }
        }

        categorySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                updateProductList()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        uploadImageBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)
            intent.addCategory(Intent.CATEGORY_OPENABLE)
            intent.type = "image/*"
            startActivityForResult(intent, 101)
        }

        addProductBtn.setOnClickListener {
            val name = productName.text.toString()
            val priceStr = productPrice.text.toString()
            val category = categorySpinner.selectedItem.toString()

            if (name.isNotEmpty() && priceStr.isNotEmpty()) {
                val priceValue = priceStr.toIntOrNull() ?: 0
                val imageStr = imageUri?.toString() ?: R.drawable.logo.toString()
                val isResource = imageUri == null

                val product = Product(name, "Rs.$priceStr", imageStr, isResource, true, category, priceValue)
                
                ProductRepository.addProduct(product)
                updateProductList()

                Toast.makeText(this, "Product Added Successfully", Toast.LENGTH_SHORT).show()
                productName.text.clear()
                productPrice.text.clear()
                imageUri = null
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<View>(R.id.backBtn).setOnClickListener { finish() }
        findViewById<View>(R.id.logoutBtn).setOnClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            finishAffinity()
        }
    }

    private fun updateProductList() {
        val selectedCategory = categorySpinner.selectedItem.toString()
        val products = ProductRepository.getProductsByCategory(selectedCategory)
        adminProductRecycler.adapter = ProductAdapter(products)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 101 && resultCode == Activity.RESULT_OK) {
            imageUri = data?.data
            imageUri?.let { uri ->
                contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            Toast.makeText(this, "Image Selected", Toast.LENGTH_SHORT).show()
        }
    }
}
