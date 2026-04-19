package com.example.shine_apps


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AdminLoginActivity : AppCompatActivity() {

    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var loginBtn: Button
    lateinit var forgot: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_login)

        email = findViewById(R.id.adminEmail)
        password = findViewById(R.id.adminPassword)
        loginBtn = findViewById(R.id.adminLoginBtn)
        forgot = findViewById(R.id.forgotPassword)

        loginBtn.setOnClickListener {

            val adminEmail = email.text.toString()
            val adminPass = password.text.toString()

            // 🔹 Hardcoded Admin Credentials
            if(adminEmail == "admin@gmail.com" && adminPass == "1234"){
                Toast.makeText(this,"Admin Login Success",Toast.LENGTH_SHORT).show()

                val intent = Intent(this, AdminDashboardActivity::class.java)
                startActivity(intent)
                finish() // Close login page after successful redirect
            }
            else{
                Toast.makeText(this,"Invalid Email or Password",Toast.LENGTH_SHORT).show()
            }
        }

        forgot.setOnClickListener {
            Toast.makeText(this,"Forgot Password Clicked",Toast.LENGTH_SHORT).show()
        }
    }
}
