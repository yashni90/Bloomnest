package com.example.bloomnest

import android.os.Bundle
import android.util.Patterns
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val nameField = findViewById<EditText>(R.id.editTextText)
        val emailField = findViewById<EditText>(R.id.editTextTextEmailAddress)
        val passwordField = findViewById<EditText>(R.id.editTextTextPassword2)
        val phoneField = findViewById<EditText>(R.id.editTextPhone)
        val signUp = {
            when {
                nameField.text.isNullOrBlank() -> nameField.error = "Enter your name"
                !Patterns.EMAIL_ADDRESS.matcher(emailField.text.toString().trim()).matches() ->
                    emailField.error = "Enter a valid email address"
                passwordField.text.toString().length < 6 ->
                    passwordField.error = "Use at least 6 characters"
                phoneField.text.isNullOrBlank() -> phoneField.error = "Enter your phone number"
                else -> {
                    Toast.makeText(this, "Account created (demo)", Toast.LENGTH_SHORT).show()
                    AppNavigation.open(this, ProductDisplay1::class.java)
                    finish()
                }
            }
        }
        findViewById<android.view.View>(R.id.button9).setOnClickListener { signUp() }
        findViewById<android.view.View>(R.id.textView20).setOnClickListener {
            AppNavigation.open(this, SignIn::class.java)
        }
        findViewById<android.view.View>(R.id.button10).setOnClickListener {
            Toast.makeText(this, "Facebook sign-up is not configured", Toast.LENGTH_SHORT).show()
        }
        findViewById<android.view.View>(R.id.button11).setOnClickListener { signUp() }
    }
}