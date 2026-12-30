package com.example.bloomnest

import android.os.Bundle
import android.util.Patterns
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val emailField = findViewById<EditText>(R.id.editTextTextEmailAddress2)
        val passwordField = findViewById<EditText>(R.id.editTextTextPassword)
        val signIn = {
            val email = emailField.text.toString().trim()
            val password = passwordField.text.toString()
            when {
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                    emailField.error = "Enter a valid email address"
                password.isBlank() -> passwordField.error = "Enter your password"
                else -> {
                    Toast.makeText(this, "Signed in (demo)", Toast.LENGTH_SHORT).show()
                    AppNavigation.open(this, ProductDisplay1::class.java)
                    finish()
                }
            }
        }
        findViewById<android.view.View>(R.id.button5).setOnClickListener { signIn() }
        findViewById<android.view.View>(R.id.button7).setOnClickListener { signIn() }
        findViewById<android.view.View>(R.id.textView16).setOnClickListener {
            AppNavigation.open(this, SignUp::class.java)
        }
        findViewById<android.view.View>(R.id.textView9).setOnClickListener {
            Toast.makeText(this, "Password reset is not configured", Toast.LENGTH_SHORT).show()
        }
        findViewById<android.view.View>(R.id.button6).setOnClickListener {
            Toast.makeText(this, "Facebook sign-in is not configured", Toast.LENGTH_SHORT).show()
        }
    }
}