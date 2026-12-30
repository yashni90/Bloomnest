package com.example.bloomnest

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductDisplay1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product_display1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<android.view.View>(R.id.button15).setOnClickListener { finish() }
        findViewById<android.view.View>(R.id.button14).setOnClickListener {
            AppNavigation.addToCart(this, "bouquet1")
            AppNavigation.open(this, ShoppingCart::class.java)
        }
        findViewById<android.view.View>(R.id.button18).setOnClickListener {
            AppNavigation.open(this, ProductDisplay2::class.java)
        }
    }
}