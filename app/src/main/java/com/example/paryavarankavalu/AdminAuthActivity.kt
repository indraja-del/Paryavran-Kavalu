package com.example.paryavarankavalu

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class AdminAuthActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private var isLogin = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_auth)

        auth = FirebaseAuth.getInstance()

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val toggle = findViewById<TextView>(R.id.tvToggle)

        btnLogin.setOnClickListener {

            val mail = email.text.toString().trim()
            val pass = password.text.toString().trim()

            if (mail.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter Email & Password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (isLogin) {

                auth.signInWithEmailAndPassword(mail, pass)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Login Success", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, AdminDashboardActivity::class.java))
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Login Failed: ${it.message}", Toast.LENGTH_LONG).show()
                    }

            } else {

                auth.createUserWithEmailAndPassword(mail, pass)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Signup Success", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, AdminDashboardActivity::class.java))
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Signup Failed: ${it.message}", Toast.LENGTH_LONG).show()
                    }
            }
        }

        toggle.setOnClickListener {
            isLogin = !isLogin
            btnLogin.text = if (isLogin) "Login" else "Sign Up"
            toggle.text = if (isLogin)
                "Don't have account? Sign Up"
            else
                "Already have account? Login"
        }
    }
}