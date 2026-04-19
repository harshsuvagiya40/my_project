package com.example.shine_apps

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class UserRegisterActivity : AppCompatActivity() {

    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var confirm: EditText
    lateinit var mobile: EditText
    lateinit var registerBtn: Button
    lateinit var loginBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_register)

        email = findViewById(R.id.userEmail)
        password = findViewById(R.id.userPassword)
        confirm = findViewById(R.id.confirmPassword)
        mobile = findViewById(R.id.mobileNumber)

        registerBtn = findViewById(R.id.registerBtn)
        loginBtn = findViewById(R.id.loginBtn)

        registerBtn.setOnClickListener {

            val e = email.text.toString().trim()
            val p = password.text.toString().trim()
            val c = confirm.text.toString().trim()

            if (e.isEmpty() || p.isEmpty() || c.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            } else if (p != c) {
                Toast.makeText(this, "Password not match", Toast.LENGTH_SHORT).show()
            } else {
                if (UserRepository.registerUser(e, p)) {
                    Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                    // Navigate to User Dashboard (UserHomeActivity)
                    val intent = Intent(this, UserHomeActivity::class.java)
                    startActivity(intent)
                    finishAffinity() // Clear all previous activities and start fresh at dashboard
                } else {
                    Toast.makeText(this, "User already exists", Toast.LENGTH_SHORT).show()
                }
            }
        }

        loginBtn.setOnClickListener {
            startActivity(Intent(this, UserLoginActivity::class.java))
        }
    }
}
