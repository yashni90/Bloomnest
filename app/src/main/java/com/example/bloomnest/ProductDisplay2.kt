package com.example.bloomnest

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductDisplay2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product_display2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<android.view.View>(R.id.button12).setOnClickListener { finish() }
        findViewById<android.view.View>(R.id.button8).setOnClickListener {
            AppNavigation.addToCart(this, "bouquet2")
            AppNavigation.open(this, ShoppingCart::class.java)
        }
        findViewById<android.view.View>(R.id.button19).setOnClickListener {
            AppNavigation.open(this, ProductDisplay3::class.java)
        }
    }
}